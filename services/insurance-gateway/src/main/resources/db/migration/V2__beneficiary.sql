CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.beneficiary (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    score INTEGER,
    note VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    priority INTEGER,
    external_id VARCHAR(40),
    status VARCHAR(12)
);

CREATE INDEX ix_beneficiary_note ON insurance.beneficiary (note);
CREATE INDEX ix_beneficiary_due_date ON insurance.beneficiary (due_date);
