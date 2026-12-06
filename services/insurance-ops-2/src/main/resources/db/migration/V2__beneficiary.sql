CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    attempts INTEGER,
    note VARCHAR(40),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    effective_date DATE,
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    priority INTEGER
);

CREATE INDEX ix_beneficiary_customer_id ON insurance.beneficiary (customer_id);
CREATE INDEX ix_beneficiary_reason_code ON insurance.beneficiary (reason_code);
