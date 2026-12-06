CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    region VARCHAR(12),
    account_id VARCHAR(40),
    reference VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    priority INTEGER,
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_beneficiary_due_date ON insurance.beneficiary (due_date);
CREATE INDEX ix_beneficiary_account_id ON insurance.beneficiary (account_id);
