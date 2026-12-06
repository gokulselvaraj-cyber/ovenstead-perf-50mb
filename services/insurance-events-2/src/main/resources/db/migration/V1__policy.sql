CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    active BOOLEAN,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    due_date DATE,
    customer_id VARCHAR(40),
    effective_date DATE,
    currency VARCHAR(40),
    reference VARCHAR(40)
);

CREATE INDEX ix_policy_approved_by ON insurance.policy (approved_by);
CREATE INDEX ix_policy_expiry_date ON insurance.policy (expiry_date);
