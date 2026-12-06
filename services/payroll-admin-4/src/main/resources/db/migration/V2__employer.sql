CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    priority INTEGER,
    region VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    term INTEGER,
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    note VARCHAR(40)
);

CREATE INDEX ix_employer_customer_id ON payroll.employer (customer_id);
CREATE INDEX ix_employer_expiry_date ON payroll.employer (expiry_date);
