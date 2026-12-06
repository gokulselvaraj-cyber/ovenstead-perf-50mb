CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    active BOOLEAN,
    score INTEGER,
    reference VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    effective_date DATE,
    account_id VARCHAR(40),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    note VARCHAR(40)
);

CREATE INDEX ix_policy_external_id ON insurance.policy (external_id);
CREATE INDEX ix_policy_customer_id ON insurance.policy (customer_id);
