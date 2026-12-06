CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    channel VARCHAR(12),
    expiry_date DATE,
    active BOOLEAN,
    priority INTEGER,
    term INTEGER,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_chargeback_expiry_date ON cards.chargeback (expiry_date);
CREATE INDEX ix_chargeback_branch_code ON cards.chargeback (branch_code);
