"""Offline coverage and layout guards. Run with Python 3 + Pillow."""
from pathlib import Path
from PIL import Image
import re

root = Path(__file__).resolve().parents[1] / 'src/main'
art = root / 'resources/assets/dimasik/images/hud'
source = (root / 'java/sg/ec/HudQuickDock.java').read_text()

def px(name):
    return float(re.search(rf'{name}_REF = ([0-9.]+)F;', source)[1]) * .25

height, pad, gap = map(px, ['BAR_HEIGHT', 'BAR_PAD', 'SLOT_GAP'])
slot = height - 2 * pad
count = source.count('new DockItem("')
width = 2 * pad + count * slot + (count - 1) * gap + px('BAR_GAP') + height
assert count == 9 and px('ICON_SIZE') < slot and (width, height) == (313, 34)
assert px('PANEL_RADIUS') == 4.5 and px('SLOT_RADIUS') == 4.5
for screen in (240, 320, 854, 1920, 3840):
    scale = min(1, screen / (width + 2 * px('RIGHT_MARGIN')))
    left = screen - (width + px('RIGHT_MARGIN')) * scale
    assert left >= 0
    for i in range(count):
        center = left + (pad + (slot + gap) * i + slot / 2) * scale
        assert left < center < screen - (height + px('BAR_GAP')) * scale

def check(path, cols, rows, side):
    im = Image.open(art / path).getchannel('A')
    assert im.size == (cols * side, rows * side)
    for y in range(0, im.height, side):
        for x in range(0, im.width, side):
            cell = im.crop((x, y, x + side, y + side))
            l, t, r, b = cell.getbbox()
            assert min(l, t, side-r, side-b) > 0
            assert sum(cell.histogram()[16:240]) > side

check('dock_icons.png', 10, 1, 128)
for mode in ('flat', 'glow'):
    check(f'watermark/logo_l_{mode}.png', 1, 6, 256)
print('PASS: dock layout, 10 icons and 12 logo bands')
