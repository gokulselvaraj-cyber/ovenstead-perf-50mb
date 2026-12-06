CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    channel VARCHAR(12),
    priority INTEGER,
    score INTEGER,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    due_date DATE,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40)
);

CREATE INDEX ix_employer_currency ON payroll.employer (currency);
CREATE INDEX ix_employer_branch_code ON payroll.employer (branch_code);
