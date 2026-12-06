CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.plan (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    expiry_date DATE,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    region VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12)
);

CREATE INDEX ix_plan_note ON collections.plan (note);
CREATE INDEX ix_plan_account_id ON collections.plan (account_id);
