#!/usr/bin/env python3
"""为每个套路页内嵌自动生成的「## 题目清单」：

按题解 frontmatter 的 topics / techniques 分组（技术词 → 题目），
<details open markdown="1"> 折叠块（OK 渲染为 Accordion，Zensical 需 md_in_html 扩展）。
题目行：相对 md 链接（OK 悬停预览 + 点击；站点自动改写为目录 URL）+ 频次 ★ + 难度。

用法:
    python3 scripts/gen_topic_lists.py           # 生成/更新全部 14 个套路页
    python3 scripts/gen_topic_lists.py --check   # CI: 有漂移则退出 1
"""
import os, re, glob, sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ALG = os.path.join(ROOT, "content", "algorithms")
PROBLEMS = os.path.join(ALG, "problems")
LIST_HEADING = "## 题目清单"
DIAGRAM_HEADING = "## 题目导图"
DOC_HEADING_RE = re.compile(r"^## (.+)$", re.M)


def parse_fm(path):
    s = open(path, encoding="utf-8").read()
    if not s.startswith("---"):
        return {}, s
    end = s.find("\n---", 3)
    if end < 0:
        return {}, s
    head = s[3:end]
    d, cur = {}, None
    for line in head.splitlines():
        m = re.match(r"^([a-zA-Z_]+):", line)
        if m:
            cur = m.group(1); d.setdefault(cur, [])
            v = line.split(":", 1)[1].strip()
            if v: d[cur].append(v.strip('"'))
        elif line.strip().startswith("- ") and cur:
            d[cur].append(line.strip()[2:].strip())
    return d, s


def strip_note(t):
    """去掉标题末尾的（英文名）等括注（支持嵌套括号、可连续多个）"""
    t = t.strip()
    while True:
        if not t or t[-1] not in ")）":
            break
        depth = 0; i = len(t) - 1
        while i >= 0:
            if t[i] in ")）": depth += 1
            elif t[i] in "(（":
                depth -= 1
                if depth == 0: break
            i -= 1
        if depth != 0 or i <= 0: break
        t = t[:i].rstrip()
    return t


def display_title(path, text):
    for line in text.splitlines():
        if line.startswith("# "):
            h = line[2:].strip(); break
    else:
        h = os.path.basename(path)[:-3]
    t = strip_note(h)
    t = re.sub(r"^(\d+)\.\s*", r"\1. ", t)
    return t.replace('"', "'")


def meta_of(text):
    m = re.search(r"频次\s*([★]+)", text); stars = m.group(1) if m else ""
    m = re.search(r"难度\s*([🟢🟡🔴])", text); diff = m.group(1) if m else ""
    return stars, diff


def collect():
    data = {}
    for f in sorted(glob.glob(os.path.join(PROBLEMS, "*.md"))):
        fm, text = parse_fm(f)
        name = os.path.basename(f)[:-3]
        stars, diff = meta_of(text)
        title = display_title(f, text)
        for topic in fm.get("topics", []):
            techs = fm.get("techniques", []) or ["其他"]
            data.setdefault(topic, {}).setdefault(techs[0], []).append(
                {"name": name, "title": title, "stars": stars, "diff": diff,
                 "freq": stars.count("★")})
    return data


def build_block(topic, tmap):
    ordered = sorted(tmap.items(), key=lambda kv: (-len(kv[1]), kv[0]))
    parts = [LIST_HEADING, "",
             "> 自动生成（`scripts/gen_topic_lists.py`）：按技术词分组；题目链接可悬停预览、点击进题解。", ""]
    for tech, items in ordered:
        items = sorted(items, key=lambda p: (-p["freq"], p["title"]))
        parts.append(f"### {tech} ({len(items)})")
        parts.append("")
        for p in items:
            meta = " · ".join([x for x in (p["stars"], p["diff"]) if x])
            parts.append(f"- [{p['title']}](problems/{p['name']}.md)" + (f" · {meta}" if meta else ""))
        parts.append("")
    return "\n".join(parts).rstrip("\n") + "\n"


def remove_section(text, heading):
    m = re.search(r"^" + re.escape(heading) + r"\s*$", text, re.M)
    if not m:
        return text
    pos = m.end()
    nxt = DOC_HEADING_RE.search(text, pos)
    end = nxt.start() if nxt else len(text)
    return (text[:m.start()] + text[end:]).rstrip() + "\n\n"


def splice(text, block):
    # 先移除旧的导图小节（若存在）与旧清单
    text = remove_section(text, DIAGRAM_HEADING)
    text = remove_section(text, LIST_HEADING)
    # 插到第一个 "# <topic>" 标题之后
    m = re.search(r"^# .*$", text, re.M)
    if m:
        i = m.end()
        return text[:i] + "\n\n" + block + text[i:].lstrip("\n")
    return text.rstrip("\n") + "\n\n" + block


def main():
    check = "--check" in sys.argv
    data = collect()
    changed = []
    for topic, tmap in data.items():
        path = os.path.join(ALG, f"{topic}.md")
        if not os.path.exists(path):
            print(f"skip {topic}: 无套路页"); continue
        old = open(path, encoding="utf-8").read()
        new = splice(old, build_block(topic, tmap))
        if new != old:
            changed.append(topic)
            if not check:
                open(path, "w", encoding="utf-8").write(new)
    print(f"topics: {len(data)}, changed: {len(changed)}", changed if len(changed) < 15 else "")
    if check and changed:
        sys.exit(1)


if __name__ == "__main__":
    main()
