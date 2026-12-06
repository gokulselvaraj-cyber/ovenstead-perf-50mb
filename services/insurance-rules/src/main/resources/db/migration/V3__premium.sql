CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    score INTEGER,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    attempts INTEGER,
    status VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    external_id VARCHAR(40)
);

CREATE INDEX ix_premium_reason_code ON insurance.premium (reason_code);
CREATE INDEX ix_premium_customer_id ON insurance.premium (customer_id);
