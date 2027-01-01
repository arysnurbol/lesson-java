CREATE TABLE customers (
                           id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           name  TEXT NOT NULL,
                           email TEXT NOT NULL UNIQUE
);

CREATE TABLE wallets (
                         id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         customer_id BIGINT NOT NULL REFERENCES customers (id),
                         currency    TEXT NOT NULL,
                         balance     NUMERIC(19, 2) NOT NULL CHECK (balance >= 0)
);

CREATE TABLE transfers (
                           id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           from_wallet_id BIGINT NOT NULL REFERENCES wallets (id),
                           to_wallet_id   BIGINT NOT NULL REFERENCES wallets (id),
                           amount         NUMERIC(19, 2) NOT NULL CHECK (amount > 0),
                           status         TEXT NOT NULL,
                           created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

