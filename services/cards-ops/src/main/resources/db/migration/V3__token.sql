CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    region VARCHAR(12),
    risk_band VARCHAR(12),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    score INTEGER,
    effective_date DATE,
    attempts INTEGER,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_token_currency ON cards.token (currency);
CREATE INDEX ix_token_reason_code ON cards.token (reason_code);
