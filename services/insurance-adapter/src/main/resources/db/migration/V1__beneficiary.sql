CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    active BOOLEAN,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    expiry_date DATE,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    status VARCHAR(12),
    effective_date DATE,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_beneficiary_due_date ON insurance.beneficiary (due_date);
CREATE INDEX ix_beneficiary_note ON insurance.beneficiary (note);
