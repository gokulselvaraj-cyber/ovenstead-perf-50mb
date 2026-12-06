CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.plan (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    region VARCHAR(12),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    reference VARCHAR(40),
    attempts INTEGER,
    priority INTEGER,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    risk_band VARCHAR(12),
    active BOOLEAN,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_plan_external_id ON collections.plan (external_id);
CREATE INDEX ix_plan_account_id ON collections.plan (account_id);
