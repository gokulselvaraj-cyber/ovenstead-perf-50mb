CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    term INTEGER,
    reference VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    score INTEGER,
    effective_date DATE,
    external_id VARCHAR(40),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_policy_currency ON insurance.policy (currency);
CREATE INDEX ix_policy_due_date ON insurance.policy (due_date);
