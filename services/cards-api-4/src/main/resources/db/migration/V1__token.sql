CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    effective_date DATE,
    due_date DATE,
    term INTEGER,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    status VARCHAR(12),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12)
);

CREATE INDEX ix_token_note ON cards.token (note);
CREATE INDEX ix_token_expiry_date ON cards.token (expiry_date);
