CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    due_date DATE,
    score INTEGER,
    channel VARCHAR(12),
    reference VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    active BOOLEAN,
    term INTEGER,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    reason_code VARCHAR(40),
    expiry_date DATE,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_premium_branch_code ON insurance.premium (branch_code);
CREATE INDEX ix_premium_currency ON insurance.premium (currency);
