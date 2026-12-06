CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    expiry_date DATE,
    channel VARCHAR(12),
    priority INTEGER,
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    effective_date DATE,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    score INTEGER,
    account_id VARCHAR(40),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_chargeback_customer_id ON cards.chargeback (customer_id);
CREATE INDEX ix_chargeback_branch_code ON cards.chargeback (branch_code);
