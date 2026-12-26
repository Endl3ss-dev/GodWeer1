#version 330

uniform sampler2D BackdropSampler;

layout(std140) uniform WatermarkData {
    vec4 Panel;
    vec4 Frame;
    vec4 Effects;
    vec4 Style;
    vec4 Accent;
};

in vec2 localPixel;
in vec2 backdropUv;
out vec4 fragColor;

vec3 backdrop(vec2 uv) {
    vec2 halfTexel = 0.5 / Frame.xy;
    return texture(BackdropSampler, clamp(uv, halfTexel, vec2(1.0) - halfTexel)).rgb;
}

vec3 gaussianBackdrop(vec2 uv) {
    if (Effects.x <= 0.001) {
        return backdrop(uv);
    }
    // One-pass 5x5 binomial Gaussian. Maximum sample offset = blurPx.
    const float weights[5] = float[5](1.0, 4.0, 6.0, 4.0, 1.0);
    vec2 stepUv = vec2(Effects.x * 0.5) / Frame.xy;
    vec3 result = vec3(0.0);
    for (int row = 0; row < 5; ++row) {
        for (int column = 0; column < 5; ++column) {
            vec2 offset = vec2(float(column - 2), float(row - 2)) * stepUv;
            result += backdrop(uv + offset) * weights[row] * weights[column];
        }
    }
    return result * (1.0 / 256.0);
}

void main() {
    vec2 halfSize = Panel.zw * 0.5;
    float radius = clamp(Frame.z, 0.0, min(halfSize.x, halfSize.y));
    vec2 p = localPixel - halfSize;
    vec2 q = abs(p) - (halfSize - vec2(radius));
    vec2 corner = max(q, vec2(0.0));
    float distanceToEdge = length(corner) + min(max(q.x, q.y), 0.0) - radius;
    float aa = max(fwidth(distanceToEdge), 1.0);
    float coverage = clamp(0.5 - distanceToEdge / aa, 0.0, 1.0);
    if (coverage <= 0.0) {
        discard;
    }

    vec2 normal;
    float cornerLength = length(corner);
    if (cornerLength > 0.0001) {
        normal = corner / cornerLength * sign(p);
    } else {
        normal = q.x > q.y ? vec2(sign(p.x), 0.0) : vec2(0.0, sign(p.y));
    }
    float interior = max(-distanceToEdge, 0.0);
    float edgeLens = 1.0 - smoothstep(0.0, max(3.0, radius), interior);
    float t = Frame.w;
    vec2 wave = vec2(
        sin(p.y * 0.08 + t) * cos(p.x * 0.028 - t * 0.7),
        cos(p.x * 0.07 - t) * sin(p.y * 0.04 + t * 0.4)
    );
    // Both Glass and LiquidGlass really move the sampled scene, not the tint.
    vec2 refraction = normal * (Effects.y * 4.0 * edgeLens);
    refraction += Effects.z * (wave * 0.65 + normal * edgeLens * 0.35);
    vec2 refractedUv = backdropUv + refraction / Frame.xy * vec2(1.0, -1.0);
    vec3 color = gaussianBackdrop(refractedUv);

    float glassSheen = Effects.y * (0.025 + edgeLens * 0.055);
    color = mix(color, vec3(0.88, 0.94, 1.0), glassSheen);
    color = mix(color, Accent.rgb, Style.y);
    // 75% Darkness matches a 0xD5101218 panel over the unmodified scene.
    float darkAlpha = min(Effects.w * (213.0 / 255.0) / 0.75, 1.0);
    color = mix(color, vec3(16.0, 18.0, 24.0) / 255.0, darkAlpha);
    float rim = (1.0 - smoothstep(0.0, 1.6, interior)) * Style.x;
    float lighting = 0.35 + 0.65 * clamp(dot(normal, normalize(vec2(-0.6, -0.8))) * 0.5 + 0.5, 0.0, 1.0);
    color = mix(color, mix(vec3(0.75, 0.84, 0.92), Accent.rgb, 0.3), rim * lighting);

    // Alpha is coverage multiplied by per-panel opacity (Style.z; 1.0 for Watermark).
    // The interior is always a complete fill, never overlapping corner/edge strips.
    fragColor = vec4(color, coverage * clamp(Style.z, 0.0, 1.0));
}
