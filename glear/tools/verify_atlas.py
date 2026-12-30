#!/usr/bin/env python3
"""Verify the MSDF atlas V-coordinate convention used by the port.

For a given font JSON + PNG it extracts the atlas rectangle of a glyph using
two different interpretations of `atlas.yOrigin` and prints both as ASCII art.
The correct interpretation is the one that renders a readable glyph.

usage: verify_atlas.py <font.json> <font.png> <character>
"""
import json
import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from pngprobe import read_png  # noqa: E402


def show(path, width, height, channels, pixels, color_type, palette,
         left, right, top, bottom, label):
    print("--- %s : png rows %d..%d ---" % (label, top, bottom))

    def sample(x, y):
        if color_type == 3:
            idx = pixels[y * width + x] * 3
            return palette[idx], palette[idx + 1], palette[idx + 2]
        off = (y * width + x) * channels
        if channels >= 3:
            return pixels[off], pixels[off + 1], pixels[off + 2]
        v = pixels[off]
        return v, v, v

    if top < 0 or bottom > height or left < 0 or right > width:
        print("  out of bounds")
        return
    for y in range(top, bottom):
        line = []
        for x in range(left, right):
            r, g, b = sample(x, y)
            line.append("#" if (r > 128 or g > 128 or b > 128) else ".")
        print("  %s" % "".join(line))


def main():
    json_path, png_path, char = sys.argv[1], sys.argv[2], sys.argv[3]
    data = json.load(open(json_path))
    atlas = data["atlas"]
    aw, ah = atlas["width"], atlas["height"]
    y_origin = atlas.get("yOrigin", "bottom")
    print("font=%s atlas=%dx%d yOrigin=%s type=%s"
          % (os.path.basename(json_path), aw, ah, y_origin, atlas.get("type")))

    target = None
    for glyph in data["glyphs"]:
        if glyph.get("unicode") == ord(char):
            target = glyph
            break
    if target is None:
        print("glyph %r not present" % char)
        return
    ab = target["atlasBounds"]
    pb = target["planeBounds"]
    print("atlasBounds=%s" % ab)
    print("planeBounds=%s" % pb)

    width, height, channels, pixels, color_type, palette = read_png(png_path)
    left = int(ab["left"])
    right = int(ab["right"])
    ab_bottom = int(ab["bottom"])
    ab_top = int(ab["top"])

    # Interpretation A: atlas bounds are already in PNG row space (top-origin).
    show(png_path, width, height, channels, pixels, color_type, palette,
         left, right, ab_top, ab_bottom, "A: png rows = atlas.top..atlas.bottom")

    # Interpretation B: atlas.yOrigin == bottom -> png row = height - atlas.y
    show(png_path, width, height, channels, pixels, color_type, palette,
         left, right, height - ab_top, height - ab_bottom,
         "B: yOrigin=bottom -> png rows = H-atlas.top..H-atlas.bottom")


if __name__ == "__main__":
    main()
