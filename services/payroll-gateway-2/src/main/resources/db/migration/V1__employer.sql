CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    attempts INTEGER,
    external_id VARCHAR(40),
    due_date DATE,
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    term INTEGER,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_employer_approved_by ON payroll.employer (approved_by);
CREATE INDEX ix_employer_expiry_date ON payroll.employer (expiry_date);
