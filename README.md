<div align="center">

<img src="assets/logo_with_name.png" alt="graybeard" width="280">

<em>He has seen your codebase before. He has opinions. He keeps them short.</em>

<br><br>

<img src="https://img.shields.io/github/stars/rodrigogmartins/graybeard?style=flat-square&color=111111&label=stars" alt="GitHub stars">
<img src="https://img.shields.io/badge/dynamic/json?url=https%3A%2F%2Fraw.githubusercontent.com%2Frodrigogmartins%2Fgraybeard%2Fmain%2F.claude-plugin%2Fplugin.json&query=%24.version&label=version&style=flat-square&color=111111" alt="Plugin version">
<img src="https://img.shields.io/badge/works%20with-Claude%20Code%20%C2%B7%20Copilot-111111?style=flat-square" alt="Works with Claude Code and GitHub Copilot">
<img src="https://img.shields.io/badge/license-MIT-111111?style=flat-square" alt="MIT license">

<br><br>

<strong>64% → 100% of standards followed.</strong> Same agent, same tasks, with and without it.
<br>
<sub>Benchmarked in Claude Code with Opus 5.5: 9 tasks on a Spring Boot API, 3 runs each. <a href="#numbers">Numbers</a></sub>

</div>

---

Every team has one. The engineer who has been paged at 3am for every shortcut
you are about to take. He does not lecture. He leaves one comment on your PR,
and it is right.

**graybeard puts him inside your AI agent.**

It is a plugin of development standards for Claude Code and GitHub Copilot:
how to work, how to structure code, how to write tests, how to shape an HTTP
contract, how to document a flow. Not generic best practices the model
already knows. The specific decisions a senior engineer makes on purpose, and
the ones an agent gets wrong unless told.

> The rules are written in English. The agent still replies in the language
> you write to it in.

## Numbers

Same agent, same tasks, with and without graybeard. Opus 5.5, 16 tasks, 3
runs each, 96 runs.

| | Without | With |
| --- | --- | --- |
| Standards followed | 64% | **100%** |
| Reviews that catch the planted problems | 0% | **100%** |
| Paginated endpoints built to the contract | 10% | **100%** |
| Cost per run | $0.17 | $0.33 |
| Time per run | 36 s | 61 s |

**And yet: it costs more.** The agent with the plugin writes the tests, the
error envelope and the report it was told to; that is the extra time. Six
tasks showed no difference at all, because the model already behaves that
way. Those rules are next to go.

### Code size

Good practice includes keeping it small. Eight coding tasks have a
hand-written reference: the smallest solution that meets the standards.
Production lines are counted against it (tests apart, they are required).

| 8 tasks, 48 runs | Without | With |
| --- | --- | --- |
| Standards followed | 72% | **100%** |
| Production lines | 277 | 385 |
| Over the reference (245) | +13% | +57% |
| Test lines | 227 | 802 |

The extra lines with the plugin are mostly the structure the standards ask
for: a response type that hides internal fields, one error code per
parameter, a file per type. Where the task is small, it writes less than
the baseline: 19 lines against 27 to format a price, 22 against 33 for an
email validator. Two short rules (no speculative sort fields, no handling
for cases the contract rules out) cut the paginated endpoint from 256 to
219 lines without losing a standard.

Method, per-task results and limits: [evals/README.md](evals/README.md).

## How it works

User-facing guide to the standards and their technical references: [Engineering standards](docs/README.md).

Instructions cost tokens on every turn, and every rule you add dilutes the
others. So graybeard loads in layers, and only the first one is always on.

| Layer | Where | When it loads |
| --- | --- | --- |
| General | `hooks/general.md` | Every session (~460 words) |
| Workflow | `skills/workflow` | Before any code change |
| Tests | `skills/tests` | When writing or reviewing tests |
| Backend | `skills/backend` | Server code, APIs, messaging |
| Frontend | `skills/frontend` | UI work |
| Docs | `skills/docs` | Docs and diagrams |
| Language | `skills/java`, ... | When touching that language |
| Review | `agents/reviewer` + `/review` | When you call it |

Skills follow the open [Agent Skills](https://agentskills.io) format: only the
name and description sit in context until the agent needs the body. A language
skill chains to the general ones it depends on, so `java` pulls in `tests`
and `backend` when the task calls for them.

**The goal was never "fewest tokens."** It is the fewest rules that change
what the agent does. If deleting a line does not change the output, the line
goes.

## Install

### Claude Code

Two prompts, one at a time:

```text
/plugin marketplace add rodrigogmartins/graybeard
```

```text
/plugin install graybeard@graybeard
```

Start a new session. That was it.

To update: `/plugin marketplace update graybeard`.

To try a local clone without publishing:

```text
/plugin marketplace add /path/to/graybeard
```

Rolling it out to a team? Add it to the project's `.claude/settings.json` and
everyone who opens the repo gets the prompt to install:

```json
{
  "extraKnownMarketplaces": {
    "graybeard": { "source": { "source": "github", "repo": "rodrigogmartins/graybeard" } }
  },
  "enabledPlugins": { "graybeard@graybeard": true }
}
```

### GitHub Copilot

Copilot reads the same skills. Clone the repo and run the installer (bash; Git
Bash on Windows):

```bash
git clone https://github.com/rodrigogmartins/graybeard.git
graybeard/scripts/install-copilot.sh                 # skills -> ~/.copilot/skills
graybeard/scripts/install-copilot.sh path/to/project # + .github/copilot-instructions.md, agent, prompt
```

The installer never overwrites a file that already exists in your project. It
lists it, and you merge by hand.

## Commands

| Command | What it does |
| --- | --- |
| `/graybeard:review [scope]` | Runs `reviewer`, a read-only reviewer with a clean context, on the current diff (or the file, use case, or commit you name). Findings ranked blocking, important, suggestion, each with file and line. In Copilot: the `review` prompt. |

Skills can also be invoked by name (`/graybeard:workflow`, `/graybeard:java`, ...),
but you should not need to: their descriptions are the trigger.

## Writing your own rules

graybeard is meant to be forked. The standards are mine; the structure is
yours.

- **Write only the delta.** If the model already does it, the rule is noise.
- **Add a rule after the second correction**, not before the first.
- **One short example beats a paragraph.**
- **The description is the trigger.** Be specific and say when to use it.
- **Enforce with tools where you can.** A lint rule costs zero tokens and never
  forgets.

New language: copy `templates/language-skill/` to `skills/<language>/`, keep
`name` equal to the folder, and bump `version` in `.claude-plugin/plugin.json`.
Run `claude plugin validate .` before you push.

The reviewer exists twice, `agents/reviewer.md` (Claude) and
`copilot/agents/reviewer.agent.md` (Copilot). Change the checklist, change both.

Want to propose a rule, a language or a benchmark case upstream? See
[CONTRIBUTING.md](CONTRIBUTING.md).

## FAQ

**Why not just a big `CLAUDE.md`?**
Because a big `CLAUDE.md` is paid on every turn and read with decreasing
attention. Layers load when they matter.

**Does it replace my project's instructions?**
No. graybeard is how you work everywhere. Your repo's `CLAUDE.md` or
`copilot-instructions.md` is how this project works. Both apply.

**Will it rewrite my architecture?**
No. The first rule is to read what exists and change only what was asked.

**What language does it answer in?**
Yours. The rules are in English; the general layer tells the agent to reply
in the user's language, and API messages follow the project's language.

## License

[MIT](LICENSE)
