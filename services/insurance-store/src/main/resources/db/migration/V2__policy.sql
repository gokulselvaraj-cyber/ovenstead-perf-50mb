CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    score INTEGER,
    channel VARCHAR(12),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    status VARCHAR(12),
    due_date DATE
);

CREATE INDEX ix_policy_branch_code ON insurance.policy (branch_code);
CREATE INDEX ix_policy_customer_id ON insurance.policy (customer_id);
