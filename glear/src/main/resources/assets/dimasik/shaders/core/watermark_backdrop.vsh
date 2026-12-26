#version 330

layout(std140) uniform WatermarkData {
    vec4 Panel;       // framebuffer x, y, width, height
    vec4 Frame;       // framebuffer width, height, corner radius, animation phase
    vec4 Effects;     // blur pixels, glass, liquid pixels, darkness
    vec4 Style;       // rim, tint, reserved, reserved
    vec4 Accent;
};

out vec2 localPixel;
out vec2 backdropUv;

void main() {
    // Two triangles cover the WHOLE panel, including a 1px antialias fringe.
    // All rounding is done by one distance field, never by overlapping strips.
    int vertex = gl_VertexID;
    vec2 corner = vec2(
        (vertex == 1 || vertex == 2 || vertex == 4) ? 1.0 : 0.0,
        (vertex == 2 || vertex == 4 || vertex == 5) ? 1.0 : 0.0
    );
    localPixel = corner * (Panel.zw + vec2(2.0)) - vec2(1.0);
    vec2 screenPixel = Panel.xy + localPixel;
    backdropUv = screenPixel / Frame.xy * vec2(1.0, -1.0) + vec2(0.0, 1.0);
    gl_Position = vec4(screenPixel / Frame.xy * vec2(2.0, -2.0) + vec2(-1.0, 1.0), 0.0, 1.0);
}
