CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    due_date DATE,
    active BOOLEAN,
    note VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    product_code VARCHAR(40),
    status VARCHAR(12),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE,
    term INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_employer_external_id ON payroll.employer (external_id);
CREATE INDEX ix_employer_expiry_date ON payroll.employer (expiry_date);
