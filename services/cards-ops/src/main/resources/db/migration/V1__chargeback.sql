CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    score INTEGER,
    external_id VARCHAR(40),
    note VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    active BOOLEAN,
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    effective_date DATE,
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_chargeback_approved_by ON cards.chargeback (approved_by);
CREATE INDEX ix_chargeback_reason_code ON cards.chargeback (reason_code);
