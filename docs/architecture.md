# Architecture

Judge (TCP server) <--> Prosecution (TCP client)
Judge (TCP server) <--> Defense (TCP client)

Each process has its own role prompt. The judge receives the full transcript and chooses a structured action. Java validates the action, routes it, records the reply and repeats. The mock mode is a fixed smoke-test sequence; live mode is AI-directed.

Protocol: HELLO, QUESTION, ARGUMENT, END. One JSON object per line. One trial per process. Invalid messages fail the trial. Future work: trial IDs, retries, persistent transcripts, stronger fairness rules, TLS, authentication and independent evaluation.
