CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.plan (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    note VARCHAR(40),
    due_date DATE,
    term INTEGER,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER,
    product_code VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    region VARCHAR(12)
);

CREATE INDEX ix_plan_reason_code ON collections.plan (reason_code);
CREATE INDEX ix_plan_expiry_date ON collections.plan (expiry_date);
