CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    priority INTEGER,
    effective_date DATE,
    product_code VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    term INTEGER,
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    status VARCHAR(12),
    score INTEGER
);

CREATE INDEX ix_token_expiry_date ON cards.token (expiry_date);
CREATE INDEX ix_token_account_id ON cards.token (account_id);
