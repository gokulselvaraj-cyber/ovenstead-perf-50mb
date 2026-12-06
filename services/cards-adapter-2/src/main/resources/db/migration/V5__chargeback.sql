CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    due_date DATE,
    note VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    expiry_date DATE,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER
);

CREATE INDEX ix_chargeback_reason_code ON cards.chargeback (reason_code);
CREATE INDEX ix_chargeback_external_id ON cards.chargeback (external_id);
