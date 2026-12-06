CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    active BOOLEAN,
    expiry_date DATE,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    branch_code VARCHAR(40),
    score INTEGER,
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    due_date DATE,
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_premium_effective_date ON insurance.premium (effective_date);
CREATE INDEX ix_premium_expiry_date ON insurance.premium (expiry_date);
