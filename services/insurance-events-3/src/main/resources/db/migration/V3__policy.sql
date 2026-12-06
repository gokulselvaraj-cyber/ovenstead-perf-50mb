CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    score INTEGER,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    expiry_date DATE,
    due_date DATE,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    reference VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_policy_currency ON insurance.policy (currency);
CREATE INDEX ix_policy_effective_date ON insurance.policy (effective_date);
