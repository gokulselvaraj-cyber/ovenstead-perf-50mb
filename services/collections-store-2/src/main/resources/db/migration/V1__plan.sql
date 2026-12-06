CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.plan (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    status VARCHAR(12),
    priority INTEGER,
    effective_date DATE,
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    account_id VARCHAR(40),
    expiry_date DATE,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_plan_effective_date ON collections.plan (effective_date);
CREATE INDEX ix_plan_reason_code ON collections.plan (reason_code);
