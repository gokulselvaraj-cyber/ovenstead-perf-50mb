CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    due_date DATE,
    product_code VARCHAR(40),
    active BOOLEAN,
    score INTEGER,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    reference VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    external_id VARCHAR(40)
);

CREATE INDEX ix_token_account_id ON cards.token (account_id);
CREATE INDEX ix_token_currency ON cards.token (currency);
