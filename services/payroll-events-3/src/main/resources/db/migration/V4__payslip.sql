CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    expiry_date DATE,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    due_date DATE,
    reference VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    region VARCHAR(12),
    status VARCHAR(12),
    active BOOLEAN,
    product_code VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_payslip_external_id ON payroll.payslip (external_id);
CREATE INDEX ix_payslip_account_id ON payroll.payslip (account_id);
