CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    active BOOLEAN,
    expiry_date DATE,
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    currency VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_chargeback_external_id ON cards.chargeback (external_id);
CREATE INDEX ix_chargeback_due_date ON cards.chargeback (due_date);
