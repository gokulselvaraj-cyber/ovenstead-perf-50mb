CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    account_id VARCHAR(40),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    term INTEGER,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12),
    effective_date DATE,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40)
);

CREATE INDEX ix_payslip_account_id ON payroll.payslip (account_id);
CREATE INDEX ix_payslip_currency ON payroll.payslip (currency);
