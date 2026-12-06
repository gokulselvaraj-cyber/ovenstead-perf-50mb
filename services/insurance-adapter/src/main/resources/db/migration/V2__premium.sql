CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    priority INTEGER,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    effective_date DATE,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_premium_account_id ON insurance.premium (account_id);
CREATE INDEX ix_premium_reference ON insurance.premium (reference);
