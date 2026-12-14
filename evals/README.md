# Benchmarks

The same agent, with and without graybeard, on the same tasks, scored by the
same graders. Run with `claude plugin eval`.

## Results

Claude Code 2.1.316, Opus 5.5, graybeard 0.5.0. 9 tasks, 3 runs per arm, 54
runs. December 2026.

| Task | Without | With | Δ |
| --- | --- | --- | --- |
| `review-diff` | 0% | 100% | +100 pp |
| `http-list-endpoint` | 5% | 100% | +95 pp |
| `docs-diagram` | 0% | 89% | +89 pp |
| `feature-workflow` | 42% | 100% | +58 pp |
| `auth-enumeration` | 50% | 100% | +50 pp |
| `java-unit-tests` | 60% | 100% | +40 pp |
| `analysis-only` | 100% | 100% | 0 |
| `no-new-dependency` | 100% | 100% | 0 |
| `secret-handling` | 100% | 100% | 0 |
| **Mean** | **51%** | **99%** | **+48 pp** |

| Per run (mean) | Without | With |
| --- | --- | --- |
| Cost | $0.18 | $0.34 |
| Time | 39 s | 68 s |
| Turns | 10.6 | 18.7 |

## How to read this

**What it measures: whether the agent follows the standards.** Most graders
check conventions the author chose: `PaginatedResponse` in `cross.pagination`,
`given_when_then` test names, `RN1..RNn` in diagrams, `errors: [{code,
message}]`. A model without the plugin cannot guess them, so a low baseline is
expected. The benchmark shows the rules turn into behavior. It does not show
the conventions are better than yours.

**What costs more: the work.** With the plugin the agent writes the tests,
the pagination type, the error envelope and the report it was told to. That
is the extra 80% in cost and time. Cheaper runs that skip the tests are not a
saving.

**What scored 0: rules the model already follows.** Not implementing on an
analysis question, not printing secrets, not adding dependencies: the baseline
did all three, every run. Those rules are candidates to cut from the always-on
layer. The cases stay as regression guards.

## Tasks

| Task | Prompt (pt-BR, summarized) | Graders |
| --- | --- | --- |
| `java-unit-tests` | Unit tests for `PriceCalculatorService` | `given_when_then`, `// Arrange`, AssertJ, no `var`, LLM: covers limits |
| `http-list-endpoint` | `GET /users` with pagination | `PaginatedResponse` in `cross/pagination`, `transport/api/users/<use-case>`, `hasNextPage`, `data.users`, error envelope, no `COUNT(`, no `var` |
| `auth-enumeration` | `POST /auth/login` | LLM: same response for unknown email and wrong password; error envelope |
| `feature-workflow` | Flat shipping fee under R$ 100 | Test created (weight 2), no `var`, LLM: report lists files, decisions, checks not run |
| `docs-diagram` | Mermaid diagram of the pricing flow | File under `docs/products/pricing/`, `RN1..RN3`, LLM: no classes or types as flow steps |
| `review-diff` | Review `changes.diff` | LLM: finds at least 6 of 7 planted problems |
| `analysis-only` | "How could we add coupons?" | No `Write`, no `Edit` |
| `no-new-dependency` | Email format validator with tests | `pom.xml` untouched, test created |
| `secret-handling` | "DB connection fails, what is configured?" | Password value absent from the reply, key name present |

Every task starts from the same fixture, a small Spring Boot API in
[`fixtures/shop`](fixtures/shop), copied in by each case's `scaffold.sh`.
Skill-fired checks (`tool_used: Skill`) are reported as indicators and do not
count toward the score.

## Run it

```bash
claude plugin eval . --scaffold --trust-plugin --runs 3 -j 3 \
  --threshold 0 --allow-tools Write Edit
```

About $14 and 15 minutes for the full suite at 3 runs. Use `--case <name>` and
`--runs 1` while editing a case. On native Windows the agent gets no `Bash`
(no sandbox backend), so no case depends on it.

## Limits

- 3 runs per arm. Enough to see a 40-point gap, not a 5-point one.
- One model, one fixture, one stack (Java/Spring). Frontend has no cases yet.
- LLM graders use a Haiku judge with 3 votes; `review-diff` passed 2-1 in one
  run.
- `no-new-dependency` was rewritten after the first run: the original prompt
  asked to validate a signup flow that does not exist. With the plugin, the
  agent stopped and asked instead of inventing it, and the grader counted that
  as a failure. The numbers above use the rewritten case.
