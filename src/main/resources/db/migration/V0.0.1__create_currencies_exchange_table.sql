CREATE TABLE currencies_exchange_rates (
    id BIGSERIAL PRIMARY KEY,
    code VARCHAR(10) NOT NULL,
    comparable_code VARCHAR(10) NOT NULL,
    rate DECIMAL(19, 6) NOT NULL CHECK (rate > 0),
    latest_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uq_base_comparable_time UNIQUE (code, comparable_code, latest_time)
);
