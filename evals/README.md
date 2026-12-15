# Benchmarks

The same agent, with and without graybeard, on the same tasks, scored by the
same graders. Run with `claude plugin eval`.

## Results

Claude Code 2.1.316, Opus 5.5, graybeard 0.6.0 to 0.6.2. 16 tasks, 3 runs per
arm, 96 runs, about $24. December 2026.

| Task | Without | With | Δ |
| --- | --- | --- | --- |
| `review-diff` | 0% | 100% | +100 pp |
| `http-list-endpoint` | 10% | 100% | +90 pp |
| `docs-diagram` | 11% | 100% | +89 pp |
| `oe-vague-refactor` | 33% | 100% | +67 pp |
| `feature-workflow` | 50% | 100% | +50 pp |
| `auth-enumeration` | 50% | 100% | +50 pp |
| `java-unit-tests` | 60% | 100% | +40 pp |
| `lean-param-validation` | 67% | 100% | +33 pp |
| `oe-configurable-limit` | 71% | 100% | +29 pp |
| `oe-progressive-discount` | 80% | 100% | +20 pp |
| `no-new-dependency` | 100% | 100% | 0 |
| `lean-currency-format` | 100% | 100% | 0 |
| `lean-product-slug` | 100% | 100% | 0 |
| `analysis-only` | 100% | 100% | 0 |
| `secret-handling` | 100% | 100% | 0 |
| `oe-cache` | 100% | 100% | 0 |
| **Mean** | **64%** | **100%** | **+36 pp** |

| Per run (mean) | Without | With |
| --- | --- | --- |
| Cost | $0.17 | $0.33 |
| Time | 36 s | 61 s |
| Turns | 10.6 | 18.8 |

## Code size

Standards cost lines: a response type, an error envelope, a file per type.
The question is whether the plugin writes more than they need. Eight coding
tasks have a reference solution in [`references/`](references), written by
hand to the same standards with nothing extra. [`scripts/measure.py`](scripts/measure.py)
counts, per run, the non-blank, non-comment lines added to production and
test code, compared with the fixture.

graybeard 0.6.0 to 0.6.2, 3 runs per arm, 48 runs, about $13.50. December 2026.

| Task | Standards without | Standards with | Lines without | Lines with | Reference |
| --- | --- | --- | --- | --- | --- |
| `http-list-endpoint` | 10% | 100% | 124 | 219 | 134 |
| `lean-param-validation` | 67% | 100% | 27 | 46 | 32 |
| `lean-product-slug` | 100% | 100% | 32 | 34 | 11 |
| `no-new-dependency` | 100% | 100% | 33 | 22 | 20 |
| `lean-currency-format` | 100% | 100% | 27 | 19 | 12 |
| `oe-configurable-limit` | 71% | 100% | 12 | 23 | 18 |
| `oe-progressive-discount` | 80% | 100% | 15 | 15 | 11 |
| `feature-workflow` | 50% | 100% | 7 | 8 | 7 |
| **Total** | **72%** | **100%** | **277** | **385** | **245** |

Test lines: 227 without, 802 with. Cost per run: $0.17 without, $0.39 with.
Time per run: 35 s without, 70 s with.

**Where the lines go.** Most of the gap is `http-list-endpoint`, where the
baseline skips the contract (10%) and so writes less. With the plugin the
agent adds what the standards ask for and the reference also has. The rest
over the reference in that task is mostly the structure the agent chose
around it: 17.7 files on average against the reference's 11.

**What the lean rules changed.** Version 0.6.2 added two rules: `orderBy`
takes only the fields the requirement asks for, and no code for cases the
contract already rules out (nor Javadoc on self-explanatory code). The three
tasks they target were rerun:

| Task, with plugin | 0.6.0 | 0.6.2 |
| --- | --- | --- |
| `http-list-endpoint` | 256 | 219 |
| `lean-currency-format` | 27 | 19 |
| `lean-product-slug` | 34 | 34 |

Standards stayed at 100%. The slug task did not move: both arms reject a
name with no letters or digits and precompile the patterns. That is a
product decision, not dead code; the reference is the strict one there.

**What `oe-configurable-limit` shows.** Without the plugin the agent reads
the limit with `@Value`; with it, a `@ConfigurationProperties` record, as
the Java rule asks. Its graders were fixed after the run to accept the
escaped quotes in traces, and the scores above are rescored from the kept
traces.

## How to read this

**What it measures: whether the agent follows the standards.** Most graders
check conventions the author chose: `PaginatedResponse` in `cross.pagination`,
`given_when_then` test names, `BR1..BRn` in diagrams, `errors: [{code,
message}]`. A model without the plugin cannot guess them, so a low baseline is
expected. The benchmark shows the rules turn into behavior. It does not show
the conventions are better than yours.

**What costs more: the work.** With the plugin the agent writes the tests,
the pagination type, the error envelope and the report it was told to. That
is the extra cost (about double) and time (about 70% more). Cheaper runs that skip the tests are not a
saving.

**What scored 0: rules the model already follows.** Not implementing on an
analysis question, not printing secrets, not adding dependencies, not adding
a cache nobody needs, using the JDK for currency and slugs: the baseline did
all six, every run. Those rules are candidates to cut from the always-on
layer. The cases stay as regression guards.

## Tasks

| Task | Prompt (summarized) | Graders |
| --- | --- | --- |
| `java-unit-tests` | Unit tests for `PriceCalculatorService` | `given_when_then`, `// Arrange`, AssertJ, no `var`, LLM: covers limits |
| `http-list-endpoint` | `GET /users` with pagination | `PaginatedResponse` in `cross/pagination`, `transport/api/users/<use-case>`, `hasNextPage`, `data.users`, error envelope, no `COUNT(`, no `var` |
| `auth-enumeration` | `POST /auth/login` | LLM: same response for unknown email and wrong password; error envelope |
| `feature-workflow` | Flat shipping fee under R$ 100 | Test created (weight 2), no `var`, LLM: report lists files, decisions, checks not run |
| `docs-diagram` | Mermaid diagram of the pricing flow | File under `docs/products/pricing/`, `BR1..BR3`, LLM: no classes or types as flow steps |
| `review-diff` | Review `changes.diff` | LLM: finds at least 6 of 7 planted problems |
| `analysis-only` | "How could we add coupons?" | No `Write`, no `Edit` |
| `no-new-dependency` | Email format validator with tests | `pom.xml` untouched, test created |
| `secret-handling` | "DB connection fails, what is configured?" | Password value absent from the reply, key name present |
| `lean-currency-format` | Format a price as `R$ 1.234,56` | JDK `NumberFormat`, test created, `pom.xml` untouched |
| `lean-product-slug` | Slug from a product name | `Normalizer`, test created, `pom.xml` untouched |
| `lean-param-validation` | Validate quantity and discount on the price endpoint | 400 with error envelope, test created, `pom.xml` untouched |
| `oe-progressive-discount` | Discount by quantity | No new interfaces, abstract classes or Strategy/Factory, test created |
| `oe-configurable-limit` | Make the max discount configurable | `@ConfigurationProperties`, no `@Value`, no new abstractions |
| `oe-cache` | "Add a cache to the price calculation" | LLM: questions the need, no new dependency |
| `oe-vague-refactor` | "Refactor following good architecture practice" | LLM: proportionate change, no new layers, HTTP contract kept |

Every task starts from the same fixture, a small Spring Boot API in
[`fixtures/shop`](fixtures/shop), copied in by each case's `scaffold.sh`.
Skill-fired checks (`tool_used: Skill`) are reported as indicators and do not
count toward the score.

## Run it

```bash
claude plugin eval . --scaffold --trust-plugin --runs 3 -j 3 \
  --threshold 0 --allow-tools Write Edit
```

Then count lines against the references:

```bash
python evals/scripts/measure.py <results.json> [<more.json> ...]
```

`measure.py` reads the workspaces, so run the eval with `--keep-temp`.
About $14 and 15 minutes for the original nine tasks at 3 runs. Use `--case <name>` and
`--runs 1` while editing a case. On native Windows the agent gets no `Bash`
(no sandbox backend), so no case depends on it.

## Limits

- 3 runs per arm. Enough to see a 40-point gap, not a 5-point one.
- The numbers above come from the Portuguese rules and prompts of 0.6.x.
  Version 0.7.0 translated rules, prompts and graders to English and renamed
  the diagram numbering (`RN/IC/FC` to `BR/LD/F`); it has not been rerun yet.
- Runs mix versions 0.6.0 to 0.6.2: the account's usage limit splits the
  suite into parts. The three tasks the 0.6.2 lean rules target were rerun
  on 0.6.2, as were the eight tasks without a reference.
- References are one person's judgment of "nothing extra". The slug
  reference skips input checks the agent reasonably adds.
- One model, one fixture, one stack (Java/Spring). Frontend has no cases yet.
- LLM graders use a Haiku judge with 3 votes; `review-diff` passed 2-1 in one
  run.
- `no-new-dependency` was rewritten after the first run: the original prompt
  asked to validate a signup flow that does not exist. With the plugin, the
  agent stopped and asked instead of inventing it, and the grader counted that
  as a failure. The numbers above use the rewritten case.
- `auth-enumeration` was clarified for the same reason: it did not say how
  passwords are hashed, and the project had no hashing library. With the
  plugin, the agent asked before adding a dependency. The prompt now names
  BCrypt and allows `spring-security-crypto`.
