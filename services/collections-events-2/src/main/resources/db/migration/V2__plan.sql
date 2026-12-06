CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.plan (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    attempts INTEGER,
    currency VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    score INTEGER,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    status VARCHAR(12)
);

CREATE INDEX ix_plan_expiry_date ON collections.plan (expiry_date);
CREATE INDEX ix_plan_account_id ON collections.plan (account_id);
