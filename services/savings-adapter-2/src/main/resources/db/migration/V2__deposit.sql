CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.deposit (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    expiry_date DATE,
    score INTEGER,
    customer_id VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    due_date DATE,
    region VARCHAR(12),
    reference VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_deposit_external_id ON savings.deposit (external_id);
CREATE INDEX ix_deposit_effective_date ON savings.deposit (effective_date);
