"""PORT-26.4 helper: checks that every mixin target (method, injection point, accessor) exists in the Minecraft jar.

Reads the mixin sources with regular expressions, so it is a quick first look and not a replacement for running the game.
"""
import pathlib, re, subprocess, sys

cp = sys.argv[1]
cache = {}


def dump(cls):
    if cls not in cache:
        out = subprocess.run(["javap", "-p", "-c", "-s", "-cp", cp, cls], capture_output=True, text=True).stdout
        members = {}
        cur = None
        for line in out.split("\n"):
            m = re.match(r"  (?:[\w.$<>\[\],? &@]+ )?([\w$<>]+(?:\.[\w$]+)*)(\(.*)?(?: throws .*)?;$", line)
            if m and not line.startswith("   "):
                name = m[1]
                if m[2] and ("." in name or name == cls):
                    name = "<init>"
                cur = [name, "", []]
                members.setdefault(name, []).append(cur)
            elif line == "  static {};":
                cur = ["<clinit>", "", []]
                members.setdefault("<clinit>", []).append(cur)
            elif cur and line.startswith("    descriptor: "):
                cur[1] = line.split(": ", 1)[1]
            elif cur and "// " in line:
                cur[2].append(line.split("// ", 1)[1].replace('"', ""))
        cache[cls] = members
    return cache[cls]


bad = 0


def report(f, msg):
    global bad
    bad += 1
    print("MIXIN", f, "|", msg)


for f in sorted(p for d in sys.argv[2:] for p in pathlib.Path(d).rglob("*.java")):
    s = re.sub(r"//.*", "", f.read_text())
    m = re.search(r"@Mixin\((.*?)\)\s*(?:@\w+.*\s*)*(?:public |abstract |final )*(?:class|interface)", s, re.S)
    if not m or "vazkii.patchouli" in s and "import net.minecraft.client.gui.screens" not in s and re.search(r"import vazkii\.patchouli\.\S*;", s) and "patchouli" in s.split("@Mixin")[0] and re.search(r"@Mixin\((\w+)", s) and re.search(r"import vazkii\.patchouli\.\S*\.%s;" % re.search(r"@Mixin\((?:value = )?(\w+|\w*)", s)[1], s):
        continue
    t = re.search(r'targets = "([^"]+)"', m[1])
    if t:
        cls = t[1]
    else:
        n = re.search(r"([\w.]+)\.class", m[1])[1]
        i = re.search(r"import ([\w.]+\.%s);" % n.split(".")[0], s)
        cls = n if n.startswith("net.") else (i[1] if i else n) + "".join("$" + x for x in n.split(".")[1:])
    members = dump(cls)
    if not members:
        report(f.name, "class not found: " + cls)
        continue
    for kind, name in re.findall(r'@(Accessor|Invoker)\("([^"]+)"\)', s):
        if name not in members:
            report(f.name, f"{kind} {cls}.{name} not found")
    consts = dict(re.findall(r'String (\w+) = "([^"]+)"', s))
    for am in re.finditer(r"@(Inject|WrapOperation|WrapWithCondition|WrapMethod|Modify\w+|Redirect)\(", s):
        d = 1
        e = am.end()
        while d:
            d += {"(": 1, ")": -1}.get(s[e], 0) if True else 0
            e += 1
        a = s[am.end():e]
        # parentheses inside strings are balanced in descriptors, so the count above holds
        mm = re.search(r"method = (\{[^}]*\}|\"[^\"]*\")", a)
        if not mm:
            continue
        for sig in re.findall(r'"([^"]*)"', mm[1]):
            name, _, desc = sig.partition("(")
            c = [x for x in members.get(name, []) if not desc or x[1] == "(" + desc]
            if not c:
                report(f.name, f"{cls}.{sig} not found; has {[x[1] for x in members.get(name, [])]}")
                continue
            refs = [r for x in c for r in x[2]]
            for tgt in re.findall(r'target = (?:"([^"]+)"|(\w+))', a):
                tg = tgt[0] or consts.get(tgt[1], "")
                q = re.match(r"L([^;]+);([\w<>$]+)(:?)(.*)", tg)
                if not q:
                    continue
                own = cls.replace(".", "/")
                want = f"{q[2]}:{q[4]}"
                if not any(r.endswith(" " + want) and q[1] == own or r.endswith(f" {q[1]}.{want}") for r in refs):
                    near = sorted({r for r in refs if re.search(r"[. ]%s:" % re.escape(q[2]), r)})
                    report(f.name, f"{cls}.{name}: no {tg}; near: {near[:4]}")
print(bad, "mixin problems")
