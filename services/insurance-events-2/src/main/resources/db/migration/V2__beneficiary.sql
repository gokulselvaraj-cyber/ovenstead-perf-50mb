CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    external_id VARCHAR(40),
    due_date DATE,
    attempts INTEGER,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_beneficiary_reference ON insurance.beneficiary (reference);
CREATE INDEX ix_beneficiary_customer_id ON insurance.beneficiary (customer_id);
