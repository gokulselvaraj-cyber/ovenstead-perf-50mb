CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    term INTEGER,
    currency VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40)
);

CREATE INDEX ix_beneficiary_effective_date ON insurance.beneficiary (effective_date);
CREATE INDEX ix_beneficiary_account_id ON insurance.beneficiary (account_id);
