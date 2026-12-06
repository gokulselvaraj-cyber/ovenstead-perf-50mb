CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    product_code VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    region VARCHAR(12),
    priority INTEGER,
    note VARCHAR(40),
    status VARCHAR(12)
);

CREATE INDEX ix_premium_customer_id ON insurance.premium (customer_id);
CREATE INDEX ix_premium_currency ON insurance.premium (currency);
