#!/usr/bin/env python3
"""Minimal Java class-file disassembler.

Prints the members of a class file and, on request, the bytecode of a method
with resolved constant-pool references. It is used to inspect Minecraft's own
classes (for example to confirm the exact visibility and behaviour of the
1.21.4 APIs the port relies on).

usage:
    javap.py <class-file>                 -> members
    javap.py <class-file> <method-name>   -> bytecode of the matching methods
"""
import struct
import sys

OPNAMES = {
    0x00: ("nop", 0), 0x01: ("aconst_null", 0), 0x02: ("iconst_m1", 0), 0x03: ("iconst_0", 0),
    0x04: ("iconst_1", 0), 0x05: ("iconst_2", 0), 0x06: ("iconst_3", 0), 0x07: ("iconst_4", 0),
    0x08: ("iconst_5", 0), 0x09: ("lconst_0", 0), 0x0a: ("lconst_1", 0), 0x0b: ("fconst_0", 0),
    0x0c: ("fconst_1", 0), 0x0d: ("fconst_2", 0), 0x0e: ("dconst_0", 0), 0x0f: ("dconst_1", 0),
    0x10: ("bipush", 1), 0x11: ("sipush", 2), 0x12: ("ldc", 1), 0x13: ("ldc_w", 2),
    0x14: ("ldc2_w", 2), 0x15: ("iload", 1), 0x16: ("lload", 1), 0x17: ("fload", 1),
    0x18: ("dload", 1), 0x19: ("aload", 1), 0x1a: ("iload_0", 0), 0x1b: ("iload_1", 0),
    0x1c: ("iload_2", 0), 0x1d: ("iload_3", 0), 0x1e: ("lload_0", 0), 0x1f: ("lload_1", 0),
    0x20: ("lload_2", 0), 0x21: ("lload_3", 0), 0x22: ("fload_0", 0), 0x23: ("fload_1", 0),
    0x24: ("fload_2", 0), 0x25: ("fload_3", 0), 0x26: ("dload_0", 0), 0x27: ("dload_1", 0),
    0x28: ("dload_2", 0), 0x29: ("dload_3", 0), 0x2a: ("aload_0", 0), 0x2b: ("aload_1", 0),
    0x2c: ("aload_2", 0), 0x2d: ("aload_3", 0), 0x2e: ("iaload", 0), 0x2f: ("laload", 0),
    0x30: ("faload", 0), 0x31: ("daload", 0), 0x32: ("aaload", 0), 0x33: ("baload", 0),
    0x34: ("caload", 0), 0x35: ("saload", 0), 0x36: ("istore", 1), 0x37: ("lstore", 1),
    0x38: ("fstore", 1), 0x39: ("dstore", 1), 0x3a: ("astore", 1), 0x3b: ("istore_0", 0),
    0x3c: ("istore_1", 0), 0x3d: ("istore_2", 0), 0x3e: ("istore_3", 0), 0x3f: ("lstore_0", 0),
    0x40: ("lstore_1", 0), 0x41: ("lstore_2", 0), 0x42: ("lstore_3", 0), 0x43: ("fstore_0", 0),
    0x44: ("fstore_1", 0), 0x45: ("fstore_2", 0), 0x46: ("fstore_3", 0), 0x47: ("dstore_0", 0),
    0x48: ("dstore_1", 0), 0x49: ("dstore_2", 0), 0x4a: ("dstore_3", 0), 0x4b: ("astore_0", 0),
    0x4c: ("astore_1", 0), 0x4d: ("astore_2", 0), 0x4e: ("astore_3", 0), 0x4f: ("iastore", 0),
    0x50: ("lastore", 0), 0x51: ("fastore", 0), 0x52: ("dastore", 0), 0x53: ("aastore", 0),
    0x54: ("bastore", 0), 0x55: ("castore", 0), 0x56: ("sastore", 0), 0x57: ("pop", 0),
    0x58: ("pop2", 0), 0x59: ("dup", 0), 0x5a: ("dup_x1", 0), 0x5b: ("dup_x2", 0),
    0x5c: ("dup2", 0), 0x5d: ("dup2_x1", 0), 0x5e: ("dup2_x2", 0), 0x5f: ("swap", 0),
    0x60: ("iadd", 0), 0x61: ("ladd", 0), 0x62: ("fadd", 0), 0x63: ("dadd", 0),
    0x64: ("isub", 0), 0x65: ("lsub", 0), 0x66: ("fsub", 0), 0x67: ("dsub", 0),
    0x68: ("imul", 0), 0x69: ("lmul", 0), 0x6a: ("fmul", 0), 0x6b: ("dmul", 0),
    0x6c: ("idiv", 0), 0x6d: ("ldiv", 0), 0x6e: ("fdiv", 0), 0x6f: ("ddiv", 0),
    0x70: ("irem", 0), 0x71: ("lrem", 0), 0x72: ("frem", 0), 0x73: ("drem", 0),
    0x74: ("ineg", 0), 0x75: ("lneg", 0), 0x76: ("fneg", 0), 0x77: ("dneg", 0),
    0x78: ("ishl", 0), 0x79: ("lshl", 0), 0x7a: ("ishr", 0), 0x7b: ("lshr", 0),
    0x7c: ("iushr", 0), 0x7d: ("lushr", 0), 0x7e: ("iand", 0), 0x7f: ("land", 0),
    0x80: ("ior", 0), 0x81: ("lor", 0), 0x82: ("ixor", 0), 0x83: ("lxor", 0),
    0x84: ("iinc", 2), 0x85: ("i2l", 0), 0x86: ("i2f", 0), 0x87: ("i2d", 0),
    0x88: ("l2i", 0), 0x89: ("l2f", 0), 0x8a: ("l2d", 0), 0x8b: ("f2i", 0),
    0x8c: ("f2l", 0), 0x8d: ("f2d", 0), 0x8e: ("d2i", 0), 0x8f: ("d2l", 0),
    0x90: ("d2f", 0), 0x91: ("i2b", 0), 0x92: ("i2c", 0), 0x93: ("i2s", 0),
    0x94: ("lcmp", 0), 0x95: ("fcmpl", 0), 0x96: ("fcmpg", 0), 0x97: ("dcmpl", 0),
    0x98: ("dcmpg", 0), 0x99: ("ifeq", 2), 0x9a: ("ifne", 2), 0x9b: ("iflt", 2),
    0x9c: ("ifge", 2), 0x9d: ("ifgt", 2), 0x9e: ("ifle", 2), 0x9f: ("if_icmpeq", 2),
    0xa0: ("if_icmpne", 2), 0xa1: ("if_icmplt", 2), 0xa2: ("if_icmpge", 2),
    0xa3: ("if_icmpgt", 2), 0xa4: ("if_icmple", 2), 0xa5: ("if_acmpeq", 2),
    0xa6: ("if_acmpne", 2), 0xa7: ("goto", 2), 0xa8: ("jsr", 2), 0xa9: ("ret", 1),
    0xaa: ("tableswitch", 0), 0xab: ("lookupswitch", 0),
    0xb0: ("areturn", 0), 0xb1: ("return", 0),
    0xb2: ("getstatic", 2), 0xb3: ("putstatic", 2), 0xb4: ("getfield", 2),
    0xb5: ("putfield", 2), 0xb6: ("invokevirtual", 2), 0xb7: ("invokespecial", 2),
    0xb8: ("invokestatic", 2), 0xb9: ("invokeinterface", 4), 0xba: ("invokedynamic", 4),
    0xbb: ("new", 2), 0xbc: ("newarray", 1), 0xbd: ("anewarray", 2), 0xbe: ("arraylength", 0),
    0xbf: ("athrow", 0), 0xc0: ("checkcast", 2), 0xc1: ("instanceof", 2),
    0xc2: ("monitorenter", 0), 0xc3: ("monitorexit", 0), 0xc4: ("wide", 0),
    0xc5: ("multianewarray", 3), 0xc6: ("ifnull", 2), 0xc7: ("ifnonnull", 2),
    0xc8: ("goto_w", 4), 0xc9: ("jsr_w", 4),
}


def parse(path):
    data = open(path, "rb").read()
    pos = [0]

    def u1():
        v = data[pos[0]]
        pos[0] += 1
        return v

    def u2():
        v = struct.unpack_from(">H", data, pos[0])[0]
        pos[0] += 2
        return v

    def u4():
        v = struct.unpack_from(">I", data, pos[0])[0]
        pos[0] += 4
        return v

    u4()
    u2()
    u2()
    cp = {}
    count = u2()
    i = 1
    while i < count:
        tag = u1()
        if tag == 1:
            length = u2()
            cp[i] = ("utf8", data[pos[0]:pos[0] + length].decode("utf8", "replace"))
            pos[0] += length
        elif tag in (7, 8, 16, 19, 20):
            cp[i] = ("ref", u2())
        elif tag == 15:
            u1()
            u2()
            cp[i] = ("mh", None)
        elif tag in (9, 10, 11):
            a = u2()
            b = u2()
            cp[i] = ("member", a, b)
        elif tag == 12:
            a = u2()
            b = u2()
            cp[i] = ("nat", a, b)
        elif tag in (3, 4, 17, 18):
            cp[i] = ("num", u4())
        elif tag in (5, 6):
            u4()
            u4()
            cp[i] = ("wide", None)
            i += 1
        else:
            raise ValueError("unknown cp tag %d" % tag)
        i += 1

    def utf(idx):
        return cp[idx][1]

    def class_name(idx):
        entry = cp[idx]
        if entry[0] == "ref":
            return utf(entry[1])
        return "?"

    def ref_text(idx):
        entry = cp[idx]
        kind = entry[0]
        if kind == "member":
            cls = class_name(entry[1])
            nat = cp[entry[2]]
            return "%s.%s%s" % (cls, utf(nat[1]), utf(nat[2]))
        if kind == "nat":
            return "%s%s" % (utf(entry[1]), utf(entry[2]))
        if kind == "ref":
            return utf(entry[1])
        if kind == "utf8":
            return entry[1]
        return "<%s>" % kind

    u2()
    u2()
    u2()
    for _ in range(u2()):
        u2()
    fields = []
    for _ in range(u2()):
        access = u2()
        name = utf(u2())
        desc = utf(u2())
        for _ in range(u2()):
            u2()
            length = u4()
            pos[0] += length
        fields.append((access, name, desc))
    methods = []
    for _ in range(u2()):
        access = u2()
        name = utf(u2())
        desc = utf(u2())
        code = None
        for _ in range(u2()):
            attr_name = utf(u2())
            length = u4()
            if attr_name == "Code":
                code = data[pos[0]:pos[0] + length]
            pos[0] += length
        methods.append((access, name, desc, code))
    return cp, utf, ref_text, fields, methods


def acc_flags(acc):
    out = []
    if acc & 0x0001:
        out.append("public")
    if acc & 0x0002:
        out.append("private")
    if acc & 0x0004:
        out.append("protected")
    if acc & 0x0008:
        out.append("static")
    if acc & 0x0010:
        out.append("final")
    return " ".join(out)


def disassemble(code, cp, utf, ref_text):
    code_len = struct.unpack_from(">I", code, 4)[0]
    body = code[8:8 + code_len]
    i = 0
    out = []
    while i < len(body):
        start = i
        op = body[i]
        i += 1
        name, arglen = OPNAMES.get(op, ("op_%02x" % op, 0))
        extra = ""
        if op in (0xb2, 0xb3, 0xb4, 0xb5, 0xb6, 0xb7, 0xb8, 0xbb, 0xbd, 0xc0, 0xc1):
            idx = struct.unpack_from(">H", body, i)[0]
            i += 2
            try:
                extra = "  // " + ref_text(idx)
            except Exception:
                extra = "  // <cp#%d>" % idx
        elif op == 0x12:
            idx = body[i]
            i += 1
            extra = "  // " + (utf(idx) if cp[idx][0] == "utf8" else str(cp[idx]))
        elif op in (0x13, 0x14):
            idx = struct.unpack_from(">H", body, i)[0]
            i += 2
            extra = "  // " + (utf(idx) if cp[idx][0] == "utf8" else str(cp[idx]))
        elif arglen:
            if arglen == 1:
                extra = "  #%d" % body[i]
            elif arglen == 2:
                extra = "  #%d" % struct.unpack_from(">h", body, i)[0]
            i += arglen
        out.append("  %4d: %-16s%s" % (start, name, extra))
    return out


def main():
    path = sys.argv[1]
    wanted = sys.argv[2] if len(sys.argv) > 2 else None
    cp, utf, ref_text, fields, methods = parse(path)
    if wanted is None:
        print("FIELDS:")
        for access, name, desc in fields:
            print("   %s : %s  [%s]" % (name, desc, acc_flags(access)))
        print("METHODS:")
        for access, name, desc, _ in methods:
            print("   %s%s  [%s]" % (name, desc, acc_flags(access)))
        return
    for access, name, desc, code in methods:
        if wanted not in name:
            continue
        print("=== %s%s  [%s] ===" % (name, desc, acc_flags(access)))
        if code:
            print("\n".join(disassemble(code, cp, utf, ref_text)))
        print()


if __name__ == "__main__":
    main()
