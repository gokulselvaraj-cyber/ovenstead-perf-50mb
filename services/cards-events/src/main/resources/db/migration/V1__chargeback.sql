CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    due_date DATE,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    external_id VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    effective_date DATE,
    amount NUMERIC(14,2),
    attempts INTEGER,
    reference VARCHAR(40)
);

CREATE INDEX ix_chargeback_note ON cards.chargeback (note);
CREATE INDEX ix_chargeback_customer_id ON cards.chargeback (customer_id);
