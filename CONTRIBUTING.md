# Contributing to graybeard

graybeard is a set of development standards an agent follows on purpose. A
contribution is welcome when it changes what the agent does, and the change
can be shown.

## What helps most

- **A rule the agent keeps getting wrong.** Show the prompt, what the agent
  did, and what it should have done.
- **A new language or framework skill.** Python, TypeScript, Go, React,
  Angular... the `frontend` skill is still a placeholder.
- **A benchmark case** for a rule that has none yet.
- **A rule to delete.** If the model already behaves that way without it,
  the rule is noise. A benchmark run with no difference between arms is the
  evidence.
- **Fixes** to the installer, the Copilot files or the docs.

Not a fit: generic advice the model already follows ("write clean code"),
rules tied to one company or product, and long tutorials. Those belong in
your fork or in [docs/](docs).

## How the repository is laid out

| Path | What it is | Loaded |
| --- | --- | --- |
| `hooks/general.md` | General rules | Every session: keep it short |
| `skills/<name>/SKILL.md` | Backend, frontend, docs, tests, workflow, languages | When the description matches the task |
| `agents/`, `commands/` | Reviewer agent and `/review` (Claude Code) | When called |
| `copilot/` | Same reviewer and prompt for Copilot | When called |
| `templates/language-skill/` | Starting point for a new language | Never |
| `docs/` | Human-readable rationale and references | Never by the agent |
| `evals/` | Benchmark suite | Never by the agent |

## Writing a rule

1. **Write only the delta.** Remove the line and run the task: if the output
   does not change, the line goes.
2. **Put it in the narrowest layer.** Java-only goes to `skills/java`, not to
   `general.md`. Every word in `general.md` is paid on every session.
3. **Be concrete.** `Limit 1 to 50, default 10` beats "use sensible limits".
   One short example beats a paragraph.
4. **Say when, not just what.** A rule with no trigger is applied everywhere
   or nowhere.
5. **Do not contradict another layer.** If a language rule overrides a
   general one, say so in the language rule.

All rule content, prompts and docs are in English.

## Adding a language

1. Copy `templates/language-skill/` to `skills/<language>/`.
2. Keep `name` equal to the folder name.
3. Write a `description` that names the language, file extensions and tools,
   and ends with "Use when...". The description is what makes the skill load.
4. Keep the line that loads the `tests` skill, and add one for `backend` or
   `frontend` if it applies.
5. Add at least one benchmark case (below).

## Adding a benchmark case

Cases live in `evals/<case>/` and run with `claude plugin eval`:

```text
evals/<case>/
  case.yaml       # name and scaffold script
  scaffold.sh     # copies a fixture into the workspace
  prompt.md       # the task, with tags, turns, timeout and allowed tools
  graders/*.md    # regex, file_exists, tool_used or llm checks
```

- **Grade behavior, not wording.** Check files and code, or ask an `llm`
  grader a yes/no question with clear PASS and FAIL criteria.
- **Give the task enough context to be done.** If a careful agent must stop
  and ask, the case measures the prompt, not the rule. Two cases in this
  suite were rewritten for that reason.
- **No `Bash`** in `allowed_tools`: native Windows has no sandbox.
- **Coding tasks can have a reference** in `evals/references/<case>/`: the
  smallest solution that meets the standards. `evals/scripts/measure.py`
  compares each run's lines with it.

Run your case on both arms before opening a pull request:

```bash
claude plugin eval . --scaffold --trust-plugin --no-publish --runs 3 \
  --threshold 0 --keep-temp --allow-tools Write Edit --case <case>
```

Put the scores of both arms in the pull request. See
[evals/README.md](evals/README.md) for the method.

## Before opening a pull request

- [ ] `claude plugin validate .` passes.
- [ ] `version` in `.claude-plugin/plugin.json` is bumped (patch for fixes,
      minor for new rules or skills).
- [ ] The reviewer checklist changed in both `agents/reviewer.md` and
      `copilot/agents/reviewer.agent.md`, if it changed at all.
- [ ] New or changed rules come with benchmark results, or a note on why
      they cannot be measured.
- [ ] Commits follow [Conventional Commits](https://www.conventionalcommits.org/)
      in English: `feat(java): ...`, `fix(evals): ...`, `docs: ...`.

## License

By contributing, you agree your contribution is licensed under the
[MIT License](LICENSE).
