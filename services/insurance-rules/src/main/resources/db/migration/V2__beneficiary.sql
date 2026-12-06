CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    due_date DATE,
    reference VARCHAR(40),
    active BOOLEAN,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    external_id VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    status VARCHAR(12),
    expiry_date DATE,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_beneficiary_currency ON insurance.beneficiary (currency);
CREATE INDEX ix_beneficiary_effective_date ON insurance.beneficiary (effective_date);
