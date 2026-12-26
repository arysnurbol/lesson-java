# Lessons 1-2: Log Analyzer

A server wrote [access.log](../mini-apps/log-analyzer/data/access.log). Build a console app that reads it and reports what is wrong with the server.

One line looks like this:

```
2026-12-26T09:00:05Z GET /api/wallets 200 35ms
```

An endpoint is the method plus the path: `GET /api/wallets`. An error is any status of 400 or above.

## Lesson 1

1. Create a branch: `git switch -c log-analyzer`
2. Parse one line into a `record LogEntry`. Write the test first.
3. Read the whole file. Some lines are broken: skip and count them, the app must not crash.
4. Count requests per status.

**Check yourself:** 1000 valid lines, 5 broken lines, 773 responses with status 200.

## Lesson 2

5. Show the 3 endpoints with the most errors.
6. Show the 3 slowest endpoints by average time.
7. Take the file path from the command line. Show a clear message if the file does not exist.

**Check yourself:** `POST /api/payments` has the most errors, 27. `GET /api/reports` is the slowest, about 1006 ms on average.

## Done when

- `./mvnw -pl mini-apps/log-analyzer test` passes
- Tests cover a valid line, an empty line, a cut-off line and a status that is not a number
- Parsing, calculating and printing are in separate classes
- `Main` only connects them
- Your work is committed in small steps

## Think about it

- What should the parser do with a broken line: return `null`, return `Optional`, or throw an exception? Choose one and be ready to defend it.
- What happens to your program if the file is 10 GB?
