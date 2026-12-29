-- 1. All customers, sorted by name
SELECT * FROM customers ORDER BY name;


-- 2. Wallets with a balance above 1000
SELECT * FROM wallets WHERE balance > 1000;

-- 3. The 3 biggest transfers
SELECT * FROM transfers ORDER BY amount DESC LIMIT 3;

-- 4. Failed transfers
SELECT * FROM transfers where status = 'FAILED';

-- 5. How many customers there are
SELECT COUNT(id) FROM customers;


-- 6. Every wallet with the name of its owner
SELECT customers.name, wallets.currency, wallets.balance
FROM wallets
         JOIN customers ON wallets.customer_id = customers.id;


-- 7. Wallets of one customer, found by email
SELECT customers.name, wallets.currency, wallets.balance
FROM wallets
         JOIN customers ON wallets.customer_id = customers.id
WHERE customers.email = 'bolat@mail.kz';


-- 8. Every transfer with the names of the sender and the receiver
SELECT t.id, sender.name AS sender, receiver.name AS receiver, t.amount
FROM transfers t
         JOIN wallets from_w ON t.from_wallet_id = from_w.id
         JOIN customers sender ON from_w.customer_id = sender.id
         JOIN wallets to_w ON t.to_wallet_id = to_w.id
         JOIN customers receiver ON to_w.customer_id = receiver.id;


-- 9. Every customer with their wallets, also those who have none
SELECT customers.name, wallets.currency, wallets.balance
FROM customers
         LEFT JOIN wallets ON wallets.customer_id = customers.id;

-- 10. Customers without a wallet
SELECT customers.name
FROM customers
         LEFT JOIN wallets ON wallets.customer_id = customers.id
WHERE wallets.id is null;

-- 11. Total balance for each currency
SELECT currency, SUM(balance)
FROM wallets
GROUP BY currency;

-- 12. How many wallets each customer has
SELECT customers.name, COUNT(wallets.id)
FROM customers
         LEFT JOIN wallets ON wallets.customer_id = customers.id
GROUP BY customers.id, customers.name;


-- 13. How much each wallet has sent
select from_wallet_id, sum(amount)
from transfers
where status = 'COMPLETED'
group by from_wallet_id;

-- 14. Customers who have more than one wallet
SELECT customers.name, COUNT(wallets.id)
FROM customers
         JOIN wallets ON wallets.customer_id = customers.id
GROUP BY customers.id, customers.name
HAVING count(wallets.id) > 1;


-- 15. Number of transfers and total amount for each status
SELECT
    status AS "Күй",
    COUNT(*) AS "Саны",
    SUM(amount) AS "Сомасы"
FROM transfers
GROUP BY status
ORDER BY status;


