CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.deposit (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    note VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    expiry_date DATE,
    currency VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    term INTEGER,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    due_date DATE,
    region VARCHAR(12),
    status VARCHAR(12)
);

CREATE INDEX ix_deposit_reference ON savings.deposit (reference);
CREATE INDEX ix_deposit_external_id ON savings.deposit (external_id);
