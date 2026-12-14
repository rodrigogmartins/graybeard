"""Measure the code each eval run produced, compared with the fixture and a reference.

Usage: python evals/scripts/measure.py <aggregate-result.json> [<more.json> ...] [--case <glob>]
Needs runs made with --keep-temp (workspaces are read from disk).

main/test: non-blank, non-comment lines added (new files count whole).
cmts: comment lines added to production code.
ref: the same count for evals/references/<case>, the smallest solution that
meets the standards. excess: main minus ref.
"""
import difflib
import fnmatch
import json
import re
import statistics
import sys
from pathlib import Path

EVALS = Path(__file__).resolve().parent.parent
FIXTURE = EVALS / "fixtures" / "shop"
REFERENCES = EVALS / "references"
ABSTRACTION = re.compile(r"\b(interface|abstract\s+class)\s+[A-Z]\w*")
COMMENT = re.compile(r"^\s*(//|/\*|\*|\*/)")


def code_lines(path):
    try:
        lines = path.read_text(encoding="utf-8").splitlines()
    except (UnicodeDecodeError, FileNotFoundError):
        return [], 0
    code = [line.strip() for line in lines if line.strip() and not COMMENT.match(line)]
    comments = sum(1 for line in lines if COMMENT.match(line))
    return code, comments


def added(old, new):
    return sum(1 for line in difflib.ndiff(old, new) if line.startswith("+ "))


def measure(workspace):
    m = {"main": 0, "test": 0, "comments": 0, "files": 0, "abstractions": 0}
    src = workspace / "src"
    for f in src.rglob("*.java") if src.exists() else []:
        rel = f.relative_to(workspace)
        original = FIXTURE / rel
        new, new_comments = code_lines(f)
        old, old_comments = code_lines(original)
        if not original.exists():
            m["files"] += 1
        is_test = rel.parts[1] == "test"
        m["test" if is_test else "main"] += added(old, new)
        if not is_test:  # Arrange/Act/Assert comments in tests are required, not noise
            m["comments"] += max(0, new_comments - old_comments)
        m["abstractions"] += len(ABSTRACTION.findall("\n".join(new))) - len(ABSTRACTION.findall("\n".join(old)))
    return m


def mean(runs):
    return {k: statistics.mean(r[k] for r in runs) for k in runs[0]}


def main():
    args = sys.argv[1:]
    pattern = "*"
    if "--case" in args:
        i = args.index("--case")
        pattern = args[i + 1]
        del args[i:i + 2]
    cases = {}
    for path in args:
        for case in json.loads(Path(path).read_text(encoding="utf-8"))["cases"]:
            cases[case["name"]] = case  # later files override earlier ones

    print(f"{'case':26} {'arm':8} {'score':>6} {'main':>5} {'ref':>5} {'excess':>7} {'test':>5} {'cmts':>5} {'files':>5} {'abstr':>5}")
    totals = {"with": [], "without": []}
    for name in sorted(cases):
        if not fnmatch.fnmatch(name, pattern):
            continue
        ref_dir = REFERENCES / name
        ref = measure(ref_dir)["main"] if ref_dir.exists() else None
        for arm in ("without", "with"):
            arm_runs = [r for r in cases[name]["arms"].get(arm, []) if not r.get("error")]
            if not arm_runs:
                continue
            runs = [measure(Path(r["tracePath"]).parent.parent / "home" / "cwd") for r in arm_runs]
            m = mean(runs)
            m["score"] = statistics.mean(r["score"] for r in arm_runs)
            excess = f"{m['main'] - ref:+7.0f}" if ref is not None else f"{'-':>7}"
            ref_text = f"{ref:5d}" if ref is not None else f"{'-':>5}"
            print(f"{name:26} {arm:8} {m['score']:6.0%} {m['main']:5.0f} {ref_text} {excess} {m['test']:5.0f} {m['comments']:5.0f} {m['files']:5.1f} {m['abstractions']:5.1f}")
            if ref is not None:
                totals[arm].append({"main": m["main"], "ref": ref, "score": m["score"]})
    for arm, rows in totals.items():
        if rows:
            main_total = sum(r["main"] for r in rows)
            ref_total = sum(r["ref"] for r in rows)
            print(f"\n{arm}: cases with reference {len(rows)} | standards {statistics.mean(r['score'] for r in rows):.0%} | "
                  f"main lines {main_total:.0f} vs reference {ref_total} ({main_total / ref_total:.2f}x)")


if __name__ == "__main__":
    main()
