CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    effective_date DATE,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    term INTEGER,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40)
);

CREATE INDEX ix_beneficiary_product_code ON insurance.beneficiary (product_code);
CREATE INDEX ix_beneficiary_effective_date ON insurance.beneficiary (effective_date);
