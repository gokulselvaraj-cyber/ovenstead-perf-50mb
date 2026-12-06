CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    due_date DATE,
    approved_by VARCHAR(40),
    priority INTEGER,
    effective_date DATE
);

CREATE INDEX ix_beneficiary_reference ON insurance.beneficiary (reference);
CREATE INDEX ix_beneficiary_branch_code ON insurance.beneficiary (branch_code);
