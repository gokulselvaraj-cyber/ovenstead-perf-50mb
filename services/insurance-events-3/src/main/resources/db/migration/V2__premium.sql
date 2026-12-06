CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    score INTEGER,
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    attempts INTEGER,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    note VARCHAR(40)
);

CREATE INDEX ix_premium_approved_by ON insurance.premium (approved_by);
CREATE INDEX ix_premium_expiry_date ON insurance.premium (expiry_date);
