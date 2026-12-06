CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    term INTEGER,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    account_id VARCHAR(40),
    effective_date DATE,
    reference VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    region VARCHAR(12)
);

CREATE INDEX ix_deduction_currency ON payroll.deduction (currency);
CREATE INDEX ix_deduction_reason_code ON payroll.deduction (reason_code);
