CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    priority INTEGER,
    term INTEGER,
    active BOOLEAN,
    account_id VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    note VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_chargeback_account_id ON cards.chargeback (account_id);
CREATE INDEX ix_chargeback_due_date ON cards.chargeback (due_date);
