#!/usr/bin/env python3
"""Dump an ASCII-art view of a glyph region inside an MSDF atlas PNG.

Used to verify whether the atlas rows are stored top-down (visual top first)
or bottom-up (baseline first), and whether the V coordinates in the font JSON
line up with the image.

usage: ascii.py <file.png> <left> <right> <top> <bottom> [threshold]
"""
import sys

sys.path.insert(0, __file__.rsplit("/", 1)[0])
from pngprobe import read_png  # noqa: E402


def main():
    path = sys.argv[1]
    left, right, top, bottom = (int(v) for v in sys.argv[2:6])
    threshold = int(sys.argv[6]) if len(sys.argv) > 6 else 40
    width, height, channels, pixels, color_type, palette = read_png(path)

    def sample(x, y):
        if color_type == 3:
            idx = pixels[y * width + x] * 3
            return palette[idx], palette[idx + 1], palette[idx + 2]
        off = (y * width + x) * channels
        if channels >= 3:
            return pixels[off], pixels[off + 1], pixels[off + 2]
        v = pixels[off]
        return v, v, v

    for y in range(max(0, top), min(height, bottom)):
        line = []
        for x in range(max(0, left), min(width, right)):
            r, g, b = sample(x, y)
            line.append("#" if (r > threshold or g > threshold or b > threshold) else ".")
        print("%4d %s" % (y, "".join(line)))


if __name__ == "__main__":
    main()
