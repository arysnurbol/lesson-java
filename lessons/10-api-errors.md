# Lesson 11: Validation, error format and API docs

The transfer API works when everything is right. Now we make it answer clearly when something is wrong: a bad amount, a missing wallet, not enough money. A client must understand what to fix, and 500 must mean only "our server is broken".

The code stays in `payflow/wallet-service`, package `learn.payflow.wallet`. The database from lesson 7 must be running.

## Steps

- [x] 1. A negative or zero amount: status 400, with `@Positive` and `@Valid`.
- [x] 2. A missing amount: status 400, with `@NotNull`.
- [x] 3. A transfer to a wallet that does not exist: status 404, with our own exception.
- [x] 4. Not enough money: status 409.
- [x] 5. One place for all errors: `@RestControllerAdvice` and `ProblemDetail`.
- [x] 6. API docs in the browser with OpenAPI.

## Done when

- `./mvnw -pl payflow/wallet-service test` passes
- Every error above has a test, written before the fix
- Every error answer has the same JSON format with a clear message
- No wrong request gives 500
- Your work is committed in small steps

## Think about it

- Why is a negative amount dangerous in a transfer?
- What is the difference between 400, 404 and 409?
- Why is it bad to show a stack trace to the client?
