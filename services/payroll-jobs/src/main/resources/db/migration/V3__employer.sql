CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    expiry_date DATE,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    score INTEGER,
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    term INTEGER,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER
);

CREATE INDEX ix_employer_account_id ON payroll.employer (account_id);
CREATE INDEX ix_employer_effective_date ON payroll.employer (effective_date);
