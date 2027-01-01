INSERT INTO cafe.cards (owner, phone, points) VALUES
    ('Асан', '+77010000001', 500),
    ('Дана', '+77010000002', 300),
    ('Болат', '+77010000003', 0),
    ('O''Neil', '+77010000004', 100);

INSERT INTO cafe.purchases (card_id, points) VALUES
    (1, 200),
    (1, 300),
    (2, 300),
    (4, 100);
