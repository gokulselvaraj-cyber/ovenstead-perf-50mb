CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    channel VARCHAR(12),
    expiry_date DATE,
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    priority INTEGER,
    account_id VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    effective_date DATE,
    amount NUMERIC(14,2),
    score INTEGER
);

CREATE INDEX ix_employer_reference ON payroll.employer (reference);
CREATE INDEX ix_employer_currency ON payroll.employer (currency);
