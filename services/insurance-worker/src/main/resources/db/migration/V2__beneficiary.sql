CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    region VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    term INTEGER,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_beneficiary_account_id ON insurance.beneficiary (account_id);
CREATE INDEX ix_beneficiary_external_id ON insurance.beneficiary (external_id);
