# Lesson 6: Bug hunt 1

A small online shop has 6 bugs. You only get complaints from customers and staff, not the causes. The code is in `mini-apps/bug-hunt-1`, package `learn.shop`.

## Rules for every bug

1. Read the complaint and find the class it is about.
2. Write a test that repeats the complaint. It must fail.
3. Find the cause.
4. Fix the code, not the test. The test turns green.
5. Say in one sentence what was wrong.

## Complaints

- [ ] 1. `Discount`: "I have a 20% discount, but I paid the full price."
- [ ] 2. `Cart`: "I pressed 'remove sold-out items' and the shop crashed."
- [ ] 3. `CustomerList`: "Our first customers are found by id, but customer 1000 is not, although we added them."
- [ ] 4. `Stock`: "We put 5 T-shirts of size M in stock, but the site shows 0."
- [ ] 5. `OrderNumbers`: "On the day of the big sale, two customers got the same order number."
- [ ] 6. `Warehouse`: "Sometimes the program freezes. There is no error, it just stops."

## Done when

- `./mvnw -pl mini-apps/bug-hunt-1 test` passes
- Every bug has a test that failed before the fix
- Your work is committed, one commit per bug

## Think about it

- Why write the failing test before the fix?
- What does the first line of a stack trace tell you, and which line do you look for next?
- How do you find out where a frozen program is stuck?
