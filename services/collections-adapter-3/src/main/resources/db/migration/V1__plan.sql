CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.plan (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    term INTEGER,
    reference VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    approved_by VARCHAR(40),
    due_date DATE,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    note VARCHAR(40)
);

CREATE INDEX ix_plan_reference ON collections.plan (reference);
CREATE INDEX ix_plan_account_id ON collections.plan (account_id);
