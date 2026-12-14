"""Measure the code each eval run produced, compared with the fixture.

Usage: python evals/scripts/measure.py <aggregate-result.json> [case-glob]
Needs a run made with --keep-temp (workspaces are read from disk).
"""
import difflib
import fnmatch
import json
import re
import statistics
import sys
from pathlib import Path

FIXTURE = Path(__file__).resolve().parent.parent / "fixtures" / "shop"
ABSTRACTION = re.compile(r"\b(interface|abstract\s+class)\s+[A-Z]\w*")


def text(path):
    try:
        return path.read_text(encoding="utf-8").splitlines()
    except (UnicodeDecodeError, FileNotFoundError):
        return []


def added_lines(old, new):
    return sum(1 for line in difflib.ndiff(old, new) if line.startswith("+ ") and line[2:].strip())


def measure(workspace):
    m = {"main": 0, "test": 0, "files": 0, "abstractions": 0}
    for f in (workspace / "src").rglob("*.java"):
        rel = f.relative_to(workspace)
        original = FIXTURE / rel
        new = text(f)
        if not original.exists():
            m["files"] += 1
        old = text(original)
        m["test" if rel.parts[1] == "test" else "main"] += added_lines(old, new)
        m["abstractions"] += len(ABSTRACTION.findall("\n".join(new))) - len(ABSTRACTION.findall("\n".join(old)))
    return m


def main():
    data = json.loads(Path(sys.argv[1]).read_text(encoding="utf-8"))
    pattern = sys.argv[2] if len(sys.argv) > 2 else "*"
    totals = {"with": [], "without": []}
    print(f"{'case':28} {'arm':8} {'main':>6} {'test':>6} {'files':>6} {'abstr':>6}")
    for case in data["cases"]:
        if not fnmatch.fnmatch(case["name"], pattern):
            continue
        for arm in ("without", "with"):
            runs = [measure(Path(r["tracePath"]).parent.parent / "home" / "cwd") for r in case["arms"].get(arm, [])]
            if not runs:
                continue
            totals[arm] += runs
            mean = {k: statistics.mean(r[k] for r in runs) for k in runs[0]}
            print(f"{case['name']:28} {arm:8} {mean['main']:6.0f} {mean['test']:6.0f} {mean['files']:6.1f} {mean['abstractions']:6.1f}")
    for arm, runs in totals.items():
        if runs:
            mean = {k: statistics.mean(r[k] for r in runs) for k in runs[0]}
            print(f"{'MEAN':28} {arm:8} {mean['main']:6.0f} {mean['test']:6.0f} {mean['files']:6.1f} {mean['abstractions']:6.1f}")


if __name__ == "__main__":
    main()
