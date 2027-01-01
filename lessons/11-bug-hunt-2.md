# Lesson 12: Bug hunt 2

A cafe gives its customers bonus cards. The service has 6 bugs, and you only get complaints. The code is in `mini-apps/bug-hunt-2`, package `learn.cafe`. It runs on port 8081 and needs the PostgreSQL container.

The data is reset at every start: card 1 Асан (500 points), 2 Дана (300), 3 Болат (0), 4 O'Neil (100).

## Rules for every bug

1. Read the complaint and find the code it is about.
2. Write a test that repeats the complaint. It must fail.
3. Find the cause.
4. Fix the code, not the test. The test turns green.
5. Say in one sentence what was wrong.

## Complaints

- [x] 1. `GET /cards/999`: "There is no card 999, but the app says everything is fine and shows an empty page."
- [x] 2. `POST /cards`: "I signed up a second time with the same phone number and got 'server error'. Is your site broken?"
- [x] 3. `GET /cards?owner=...`: "The cashier can't find my card, the search crashes. My name is O'Neil."
- [x] 4. `POST /gifts`: "I gave 100 points to a friend but mistyped the card number. I got an error, and my points are gone."
- [x] 5. `GET /report`: "Болат has a card but has bought nothing yet. The report doesn't show him at all, it should show 0."
- [x] 6. `POST /cards/1/purchases`: "My wife and I paid with the same card at the same moment. We got points for only one purchase."

## Done when

- `./mvnw -pl mini-apps/bug-hunt-2 test` passes
- Every bug has a test that failed before the fix
- Your work is committed, one commit per bug

## Think about it

- When should an API answer 4xx, and when 5xx?
- What could an attacker do with the search from complaint 3?
- Why does `@Transactional` alone not fix complaint 6?
