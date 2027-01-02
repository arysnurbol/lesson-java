# Java backend: roadmap to middle level

**Dates:** 26 December 2026 to 30 January 2027. 30 lessons of 2-3 hours, one catch-up day a week, then a final exam.
**Stack:** Java 21, Spring Boot 4.2, Maven, PostgreSQL, Kafka, containers (Podman).

## 1. What the vacancies ask for

Requirements from 7 postings, read on 26 December 2026.

| Skill | Postings | Where we learn it |
|---|---|---|
| Spring Boot | 7 of 7 | Weeks 2-5 |
| SQL, relational databases | 6 of 7 | Week 2 |
| Docker | 6 of 7 | Weeks 2, 4 |
| REST API | 5 of 7 | Week 2 |
| Microservices | 5 of 7 | Week 4 |
| Kafka or another message queue | 4 of 7 | Week 4 |
| Automated tests | 4 of 7 | Every week |
| Kubernetes | 4 of 7 | Week 5, basics only |
| Hibernate / JPA | 3 of 7 | Week 3 |
| Multithreading | 3 of 7 | Week 1 |
| Code review | 3 of 7 | Every lesson |
| CI/CD | 3 of 7 | Week 5 |

Some postings list a skill as required, others as desirable or only in the stack; both are counted.

Postings say Docker; we run Podman. The Dockerfile, images and Compose file are the same, and most commands differ only in the name.

### The postings

| Company | Role | Posted | Status |
|---|---|---|---|
| [ИЦ АЙ-ТЕКО](https://talent-move.ru/jobs/middle-java-developer-its-remote-041126-292364/) | Middle, integration services, remote | 4 Nov 2026 | Not shown |
| [Цифровые привычки](https://hack-offer.tech/vacancy/26255-java-razrabotchik) | Middle, remote | 27 Oct 2026 | Not shown |
| [Т-Банк](https://hack-offer.tech/vacancy/26596-java-razrabotchik-middle-senior) | Middle+/Senior, remote | 27 Oct 2026 | Not shown |
| [АПХ ЭКО-культура](https://hack-offer.tech/vacancy/25246-java-razrabotchik-mikroservisy) | Middle, microservices, remote | 25 Oct 2026 | Not shown |
| [PwC](https://freehire.me/jobs/java-backend-developer-springboot-microservices-pwc-spr4pr2g) | Associate, Bangalore | Dates on the page conflict | Shown as open |
| [Цифра банк](https://hh.ru/vacancy/129044552) | Middle, remote | Early 2026 | Archived in March 2026 |
| [Jobtailor](https://freehire.me/jobs/java-developer-mid-level-jobtailor-m4ka27kr) | Mid-level, São Paulo | 10 Aug 2026 | Closed in September 2026 |

**Main target: АПХ ЭКО-культура.** It describes middle-level work in the most detail: service boundaries, API contracts, transactions, retries, data consistency, unit and integration tests, code review, and understanding existing code without help.

**The gap this course can't close:** six of the seven ask for 3+ years of experience. Five weeks can give you the skills and a project to show, not the years. Apply anyway, and also apply to junior+ roles.

## 2. What we build

Three mini apps in week 1, then one project that grows until the end.

**Main project: PayFlow, a wallet and payments system.** It fits the bank and integration roles above, and it forces the hard topics: money, transactions, concurrency, duplicate requests and failures between services.

```
client -> wallet-service -> PostgreSQL
               |
             Kafka
               |
       notification-service -> PostgreSQL
```

## 3. How each lesson works

| Part | Time | What happens |
|---|---|---|
| Theory | 15 min | Only what today's task needs |
| Build | 80-100 min | You write the code; I give hints, not solutions |
| Review | 20 min | I review it like a pull request, and you fix it |
| Questions | 10 min | 3 interview questions on the topic |

**Team rules, from day 1:**

- One branch per task, small commits, clear messages.
- No task is done without tests.
- Every bug fix starts with a test that fails.
- Every important design decision gets a short note in `docs/adr/`: the problem, the options, the choice and why.

**Bug hunts:** each week I give you code with hidden bugs and only a user complaint, such as "the balance is sometimes wrong". You reproduce it, find the cause, write a failing test and fix it.

## 4. Schedule

### Week 1: Java core (26 December - 1 January)

| # | Date | Practice | Topics |
|---|---|---|---|
| 1 | 26 Dec | Level check, then start **Log Analyzer** | Maven, Git, collections |
| 2 | 27 Dec | Finish Log Analyzer: top errors, slowest endpoints | Streams, records, exceptions, files |
| 3 | 28 Dec | **LRU cache** written from scratch | Generics, `equals`/`hashCode`, how `HashMap` works |
| 4 | 29 Dec | **Bank Simulator**: transfers from many threads | Threads, race conditions, locks, deadlock |
| 5 | 30 Dec | Bank Simulator with a thread pool | `ExecutorService`, `CompletableFuture`, virtual threads |
| 6 | 31 Dec | **Bug hunt 1:** 6 bugs in core Java code | Debugger, stack traces, thread dumps |
| | 1 Jan | Rest or catch up | |

**Result:** 3 small tested apps, and you can explain a race condition from your own code.

### Week 2: SQL, HTTP and Spring Boot (2 - 8 January)

| # | Date | Practice | Topics |
|---|---|---|---|
| 7 | 2 Jan | PayFlow schema and 15 queries | Podman Compose, joins, grouping, constraints |
| 8 | 3 Jan | Transfer money with plain JDBC | Transactions, isolation levels, row locks |
| 9 | 4 Jan | Make a slow query fast on 1 million rows | Indexes, `EXPLAIN ANALYZE` |
| 10 | 5 Jan | First wallet REST API | HTTP, status codes, Spring beans, layers |
| 11 | 6 Jan | Validation, error format, API docs | DTOs, `ProblemDetail`, OpenAPI |
| 12 | 7 Jan | **Bug hunt 2:** broken API and SQL | Wrong statuses, SQL injection, lost updates |
| | 8 Jan | Rest or catch up | |

**Result:** a working wallet API with correct transactions.

### Week 3: Data, security, tests and architecture (9 - 15 January)

| # | Date | Practice | Topics |
|---|---|---|---|
| 13 | 9 Jan | Move to JPA, add migrations | Hibernate, entity states, Flyway |
| 14 | 10 Jan | Find and fix N+1 queries | Fetching, `@Transactional` traps, optimistic locking |
| 15 | 11 Jan | Login and roles | Spring Security, JWT, 401 and 403 |
| 16 | 12 Jan | Full test suite | Mockito, Testcontainers with Podman, what to test where |
| 17 | 13 Jan | Restructure PayFlow, write 2 design notes | Modules, dependencies, hexagonal architecture |
| 18 | 14 Jan | **Bug hunt 3:** JPA and security | Lazy loading, missing rollback, access to another user's wallet |
| | 15 Jan | Rest or catch up | |

**Result:** a secure, tested monolith whose structure you can defend.

### Week 4: Microservices and Kafka (16 - 22 January)

| # | Date | Practice | Topics |
|---|---|---|---|
| 19 | 16 Jan | Safe repeated payments | Idempotency keys |
| 20 | 17 Jan | Create notification-service, send events | Kafka topics, partitions, consumer groups |
| 21 | 18 Jan | Never lose an event | Outbox pattern, duplicates, dead-letter topic |
| 22 | 19 Jan | Call an unreliable exchange-rate API | Timeouts, retries, circuit breaker |
| 23 | 20 Jan | Run everything with one command; add a cache | Dockerfile, Compose, Redis |
| 24 | 21 Jan | **Bug hunt 4:** distributed failures | Duplicate messages, wrong order, stuck consumer |
| | 22 Jan | Rest or catch up | |

**Result:** two services that keep data correct when one of them fails.

### Week 5: Production and interviews (23 - 30 January)

| # | Date | Practice | Topics |
|---|---|---|---|
| 25 | 23 Jan | Logs, metrics and a dashboard | Actuator, Prometheus, Grafana, trace IDs |
| 26 | 24 Jan | Load test, then fix the bottleneck | Connection pool, heap dumps, garbage collection |
| 27 | 25 Jan | CI pipeline and a basic deployment | GitHub Actions, Kubernetes pods, services, probes |
| 28 | 26 Jan | **Bug hunt 5:** unfamiliar legacy service | Reading code, safe refactoring |
| 29 | 27 Jan | Design 2 systems on paper | Requirements, trade-offs, scaling |
| 30 | 28 Jan | Mock interview, README, CV text | Java, SQL, Spring, Kafka questions |
| | 29 Jan | Catch up | |
| | 30 Jan | **Final exam** | See below |

## 5. Final exam (30 January)

Without help from AI or tutorials:

1. Add a new feature to PayFlow with tests, in 90 minutes.
2. Find and fix 3 out of 4 hidden bugs in 60 minutes.
3. Explain PayFlow's architecture and defend 3 decisions in 15 minutes.

## 6. If we fall behind

Cut in this order: Kubernetes, Redis, Grafana, OpenAPI. **Never cut:** transactions, tests, concurrency, bug hunts.

## 7. Progress

- [x] Week 1: Java core
  - [x] Lessons 1-2: Log Analyzer (finished 27 December, PR #1)
  - [x] Lesson 3: LRU cache (finished 28 December, steps in [lessons/02-lru-cache.md](lessons/02-lru-cache.md))
  - [x] Lesson 4: Bank Simulator, transfers from many threads (finished 28 December, steps in [lessons/03-bank-simulator.md](lessons/03-bank-simulator.md))
  - [x] Lesson 5: Bank Simulator with a thread pool (finished 28 December, steps in [lessons/04-thread-pool.md](lessons/04-thread-pool.md))
  - [x] Lesson 6: Bug hunt 1 (finished 28 December, steps in [lessons/05-bug-hunt-1.md](lessons/05-bug-hunt-1.md))
- [x] Week 2: SQL, HTTP and Spring Boot
  - [x] Lesson 7: PayFlow schema and 15 queries (finished 29 December, steps in [lessons/06-payflow-sql.md](lessons/06-payflow-sql.md))
  - [x] Lesson 8: Transfer money with plain JDBC (finished 30 December, steps in [lessons/07-jdbc-transfer.md](lessons/07-jdbc-transfer.md))
  - [x] Lesson 9: Make a slow query fast on 1 million rows (finished 30 December, steps in [lessons/08-slow-query.md](lessons/08-slow-query.md))
  - [x] Lesson 10: First wallet REST API (finished 31 December, steps in [lessons/09-wallet-api.md](lessons/09-wallet-api.md))
  - [x] Lesson 11: Validation, error format, API docs (finished 31 December, steps in [lessons/10-api-errors.md](lessons/10-api-errors.md))
  - [x] Lesson 12: Bug hunt 2 (finished 1 January, steps in [lessons/11-bug-hunt-2.md](lessons/11-bug-hunt-2.md))
- [ ] Week 3: Data, security, tests and architecture
  - [x] Lesson 13: Move to JPA, add migrations (finished 1 January, steps in [lessons/12-jpa-flyway.md](lessons/12-jpa-flyway.md))
  - [x] Lesson 14: Find and fix N+1 queries (finished 2 January, steps in [lessons/13-n-plus-one.md](lessons/13-n-plus-one.md))
  - [x] Lesson 15: Login and roles (finished 2 January, steps in [lessons/14-login-roles.md](lessons/14-login-roles.md))
- [ ] Week 4: Microservices and Kafka
- [ ] Week 5: Production and interviews
- [ ] Final exam
