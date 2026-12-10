# TarkaVed AI (तर्कवेद)

**Intelligence in Pursuit of Truth.**

TarkaVed combines *Tarka* (logical reasoning) and *Ved* (knowledge). It is an experimental multi-agent AI research platform, starting with autonomous courtroom simulation. See [the research proposal](README-RESEARCH.md) for the motivation, methodology and long-term vision.

The courtroom prototype is a small Java project that simulates a courtroom using three AI agents. A prosecution lawyer and a defense lawyer argue a case. An AI judge decides who speaks next, asks questions and gives a verdict. No human needs to type each message.

## How it works

1. Start the judge application (TCP server).
2. Start both lawyer applications (TCP clients).
3. The judge loads a fictional case and asks its AI model what to do next.
4. Java sends the judge's question and case context to the selected lawyer over TCP.
5. The lawyer uses its AI model to answer. The judge receives the answer and repeats the process.
6. The judge can finish with a verdict after both lawyers have spoken. Java enforces a turn limit and timeouts. If the limit is reached without a verdict, the trial ends as incomplete.

The AI judge chooses the speaker; Java does not alternate speakers automatically.

## Technology stack

| Technology | Why |
|---|---|
| Java 21 | Core application and orchestration |
| Maven | Multi-module build |
| Spring Boot | Configuration and application lifecycle |
| LangChain4j | Role-based AI services and structured judge decisions |
| OpenAI API | Example LLM provider (configurable model) |
| Java TCP sockets | Persistent connections between applications |
| Jackson | Newline-delimited JSON messages |

## Project folders

- `common`: shared message protocol and TCP helpers.
- `judge-agent`: AI judge, validation and trial loop.
- `prosecution-agent`: AI prosecution lawyer.
- `defense-agent`: AI defense lawyer.
- `datasets`: sample case and separately stored reference outcome.
- `docs`: architecture and research ideas.

## Run locally

Install JDK 21 and Maven 3.9+. From this folder run `mvn clean package`.

The default mode is **mock**, so you can test TCP and the trial loop without an API key. Open three terminals in the project root:

```sh
java -jar judge-agent/target/judge-agent-0.1.0.jar
java -jar prosecution-agent/target/prosecution-agent-0.1.0.jar
java -jar defense-agent/target/defense-agent-0.1.0.jar
```

Start the judge first. It listens on localhost port 9000. Each process exits when the trial ends. The judge prints the transcript and outcome. Mock decisions are scripted solely for testing; they are not AI reasoning.

For real AI, set `AI_MODE=live` and `OPENAI_API_KEY` in all three terminals before starting the applications. Optionally set `AI_MODEL` (default `gpt-4.1-mini`). API usage may cost money. Do not commit your key. Configuration also supports `TCP_HOST`, `TCP_PORT`, `MAX_TURNS` and `CASE_FILE` (judge only). Run from the project root so the default case path resolves.

## Use cases

- Replay historical cases using verified case facts and laws, without supplying the original judgment.
- Practice courtroom arguments in a fictional case.
- Compare different models as judges and lawyers.
- Compare AI-directed debate with a fixed-turn baseline (future extension).
- Test whether additional evidence changes a verdict.

## What to measure

Verdict agreement, evidence accuracy, fabricated citations, fairness of turn selection, number of turns, response latency, token use and cost. The starter logs turn latency and transcript; automated scoring, token tracking, RAG and dashboards are future work. Historical agreement is not proof of legal correctness; use independent expert review and consider model knowledge of famous cases.

## Scope

Educational simulation only, not legal advice. The sample case is fictional. This starter uses localhost TCP without authentication or TLS; do not expose it publicly. No database or external orchestration framework is required. Build and live API execution have not been verified in the authoring environment.
