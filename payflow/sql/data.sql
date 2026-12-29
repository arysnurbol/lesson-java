INSERT INTO customers (name, email) VALUES
                                        ('Асан', 'asan@mail.kz'),
                                        ('Дана', 'dana@mail.kz'),
                                        ('Болат', 'bolat@mail.kz'),
                                        ('Айгүл', 'aigul@mail.kz');

INSERT INTO wallets (customer_id, currency, balance) VALUES
                                                         (1, 'KZT', 5000),
                                                         (1, 'USD', 200),
                                                        (2, 'KZT', 1500),
                                                        (3, 'KZT', 800),
                                                        (3, 'USD', 50);

INSERT INTO transfers (from_wallet_id, to_wallet_id, amount, status) VALUES
                                                                         (1, 3, 1000, 'COMPLETED'),
                                                                         (3, 1, 300, 'COMPLETED'),
                                                                         (1, 4, 2500, 'COMPLETED'),
                                                                         (4, 3, 5000, 'FAILED'),
                                                                         (2, 5, 20, 'COMPLETED'),
                                                                         (3, 4, 700, 'COMPLETED'),
                                                                         (5, 2, 100, 'FAILED'),
                                                                         (4, 1, 150, 'PENDING');
