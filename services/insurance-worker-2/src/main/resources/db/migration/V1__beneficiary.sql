CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    approved_by VARCHAR(40),
    attempts INTEGER,
    due_date DATE,
    priority INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    reason_code VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    status VARCHAR(12)
);

CREATE INDEX ix_beneficiary_external_id ON insurance.beneficiary (external_id);
CREATE INDEX ix_beneficiary_expiry_date ON insurance.beneficiary (expiry_date);
