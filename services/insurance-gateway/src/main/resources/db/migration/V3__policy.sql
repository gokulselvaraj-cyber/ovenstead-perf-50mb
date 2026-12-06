CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    active BOOLEAN,
    currency VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    due_date DATE,
    attempts INTEGER,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_policy_customer_id ON insurance.policy (customer_id);
CREATE INDEX ix_policy_account_id ON insurance.policy (account_id);
