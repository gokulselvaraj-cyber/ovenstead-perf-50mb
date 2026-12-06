CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.rate_change (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    attempts INTEGER,
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    term INTEGER,
    reference VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    active BOOLEAN,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    external_id VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_rate_change_due_date ON savings.rate_change (due_date);
CREATE INDEX ix_rate_change_reference ON savings.rate_change (reference);
