CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    status VARCHAR(12),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    region VARCHAR(12),
    product_code VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    term INTEGER,
    approved_by VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_token_account_id ON cards.token (account_id);
CREATE INDEX ix_token_due_date ON cards.token (due_date);
