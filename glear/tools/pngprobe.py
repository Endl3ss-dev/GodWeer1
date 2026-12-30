#!/usr/bin/env python3
"""Minimal PNG reader used to verify the orientation of the MSDF font atlases.

Decodes an 8-bit RGB/RGBA PNG and reports, for a given rectangle, the rows
that contain ink. This confirms whether the atlas image is stored top-down
(row 0 = visual top) or bottom-up.

usage: pngprobe.py <file.png> [left right top bottom]
"""
import struct
import sys
import zlib


def read_png(path):
    data = open(path, "rb").read()
    assert data[:8] == b"\x89PNG\r\n\x1a\n", "not a PNG"
    pos = 8
    idat = b""
    width = height = bit_depth = color_type = None
    palette = None
    while pos < len(data):
        length = struct.unpack_from(">I", data, pos)[0]
        ctype = data[pos + 4:pos + 8]
        chunk = data[pos + 8:pos + 8 + length]
        pos += 12 + length
        if ctype == b"IHDR":
            width, height, bit_depth, color_type, comp, filt, interlace = struct.unpack(">IIBBBBB", chunk)
            assert bit_depth == 8, "only 8 bit PNGs are supported"
            assert interlace == 0, "interlaced PNGs are not supported"
        elif ctype == b"IDAT":
            idat += chunk
        elif ctype == b"PLTE":
            palette = chunk
        elif ctype == b"IEND":
            break
    raw = zlib.decompress(idat)
    channels = {0: 1, 2: 3, 3: 1, 4: 2, 6: 4}[color_type]
    stride = width * channels
    out = bytearray(height * stride)
    prev = bytearray(stride)
    src = 0
    for y in range(height):
        f = raw[src]
        src += 1
        line = bytearray(raw[src:src + stride])
        src += stride
        if f == 1:
            for i in range(channels, stride):
                line[i] = (line[i] + line[i - channels]) & 0xFF
        elif f == 2:
            for i in range(stride):
                line[i] = (line[i] + prev[i]) & 0xFF
        elif f == 3:
            for i in range(stride):
                left = line[i - channels] if i >= channels else 0
                line[i] = (line[i] + ((left + prev[i]) >> 1)) & 0xFF
        elif f == 4:
            for i in range(stride):
                a = line[i - channels] if i >= channels else 0
                b = prev[i]
                c = prev[i - channels] if i >= channels else 0
                p = a + b - c
                pa, pb, pc = abs(p - a), abs(p - b), abs(p - c)
                pr = a if (pa <= pb and pa <= pc) else (b if pb <= pc else c)
                line[i] = (line[i] + pr) & 0xFF
        out[y * stride:(y + 1) * stride] = line
        prev = line
    return width, height, channels, bytes(out), color_type, palette


def main():
    path = sys.argv[1]
    width, height, channels, pixels, color_type, palette = read_png(path)
    print("%s: %dx%d channels=%d colorType=%d" % (path, width, height, channels, color_type))

    if len(sys.argv) > 4:
        left, right, top, bottom = (int(v) for v in sys.argv[2:6])
    else:
        left, right, top, bottom = 0, width, 0, height

    def sample(x, y):
        if color_type == 3:
            idx = pixels[y * width + x] * 3
            return palette[idx], palette[idx + 1], palette[idx + 2]
        off = (y * width + x) * channels
        if channels >= 3:
            return pixels[off], pixels[off + 1], pixels[off + 2]
        v = pixels[off]
        return v, v, v

    ink_rows = []
    for y in range(max(0, top), min(height, bottom)):
        count = 0
        for x in range(left, min(right, width)):
            r, g, b = sample(x, y)
            if r > 40 or g > 40 or b > 40:
                count += 1
        if count:
            ink_rows.append((y, count))
    if not ink_rows:
        print("no ink found")
        return
    print("ink rows (row index: pixel count): first=%s last=%s total=%d"
          % (ink_rows[0], ink_rows[-1], len(ink_rows)))
    print("  rows between %d and %d" % (ink_rows[0][0], ink_rows[-1][0]))


if __name__ == "__main__":
    main()
