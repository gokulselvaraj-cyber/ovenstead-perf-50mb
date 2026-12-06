CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    term INTEGER,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    expiry_date DATE,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    product_code VARCHAR(40),
    note VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_beneficiary_effective_date ON insurance.beneficiary (effective_date);
CREATE INDEX ix_beneficiary_approved_by ON insurance.beneficiary (approved_by);
