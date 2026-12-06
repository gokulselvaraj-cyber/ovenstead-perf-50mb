CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    external_id VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    due_date DATE,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    active BOOLEAN,
    currency VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40)
);

CREATE INDEX ix_policy_reference ON insurance.policy (reference);
CREATE INDEX ix_policy_external_id ON insurance.policy (external_id);
