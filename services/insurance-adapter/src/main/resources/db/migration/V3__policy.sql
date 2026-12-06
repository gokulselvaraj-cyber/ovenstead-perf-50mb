CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    region VARCHAR(12),
    account_id VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    active BOOLEAN,
    term INTEGER,
    risk_band VARCHAR(12),
    due_date DATE
);

CREATE INDEX ix_policy_external_id ON insurance.policy (external_id);
CREATE INDEX ix_policy_branch_code ON insurance.policy (branch_code);
