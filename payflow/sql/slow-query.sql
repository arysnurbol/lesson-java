DROP TABLE IF EXISTS big_transfers;

CREATE TABLE big_transfers (
                               id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                               from_wallet_id BIGINT NOT NULL,
                               to_wallet_id   BIGINT NOT NULL,
                               amount         NUMERIC(19, 2) NOT NULL,
                               created_at     TIMESTAMPTZ NOT NULL
);

INSERT INTO big_transfers (from_wallet_id, to_wallet_id, amount, created_at)
SELECT 1 + n % 10000,
       1 + (n + 1) % 10000,
       1 + n % 500,
       now() - n * INTERVAL '1 minute'
FROM generate_series(1, 1000000) AS n;

CREATE INDEX big_transfers_from_idx ON big_transfers (from_wallet_id);
SELECT * FROM big_transfers WHERE from_wallet_id = 42;

SELECT * FROM big_transfers
WHERE from_wallet_id = 42
ORDER BY created_at DESC
    LIMIT 10;


CREATE INDEX big_transfers_from_created_idx ON big_transfers (from_wallet_id, created_at);


-- Slow: the index is not used
SELECT * FROM big_transfers WHERE from_wallet_id + 1 = 43;
