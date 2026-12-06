CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER
);

CREATE INDEX ix_employer_external_id ON payroll.employer (external_id);
CREATE INDEX ix_employer_approved_by ON payroll.employer (approved_by);
