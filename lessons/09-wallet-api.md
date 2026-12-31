# Lesson 10: First wallet REST API

Until now only our own code could read a wallet. A REST API lets a browser, a phone app or another service do it over HTTP. Spring Boot starts the web server and connects the pieces for us.

The code goes in `payflow/wallet-service`, package `learn.payflow.wallet`. The database from lesson 7 must be running.

## Steps

- [x] 1. `GET /hello` returns a text. Open it in the browser.
- [x] 2. `GET /wallets/{id}` returns a wallet as JSON, with made-up values for now.
- [x] 3. `WalletRepository` with `JdbcClient`: the wallet comes from the database.
- [x] 4. A wallet that does not exist: status 404.
- [x] 5. `WalletService` between the controller and the repository: three layers.
- [x] 6. `POST /transfers` moves money in one transaction, with `@Transactional`.
- [x] 7. Tests with `MockMvc`: 200, 404 and a transfer.

## Done when

- `./mvnw -pl payflow/wallet-service test` passes
- `http://localhost:8080/wallets/1` shows the wallet from the database
- A missing wallet gives 404, not 500
- The controller has no SQL, the repository knows nothing about HTTP
- Your work is committed in small steps

## Think about it

- What is the difference between 200, 404 and 500?
- Who creates the `WalletRepository` object, if you never write `new`?
- What does `@Transactional` do for you, compared to lesson 8?
