CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    active BOOLEAN,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    effective_date DATE,
    reference VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_token_currency ON cards.token (currency);
CREATE INDEX ix_token_customer_id ON cards.token (customer_id);
