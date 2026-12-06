CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    expiry_date DATE,
    score INTEGER,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    term INTEGER,
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    due_date DATE,
    attempts INTEGER,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_policy_approved_by ON insurance.policy (approved_by);
CREATE INDEX ix_policy_customer_id ON insurance.policy (customer_id);
