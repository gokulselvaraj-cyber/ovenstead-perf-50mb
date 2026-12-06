CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    due_date DATE,
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    expiry_date DATE,
    score INTEGER,
    reference VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_payslip_due_date ON payroll.payslip (due_date);
CREATE INDEX ix_payslip_external_id ON payroll.payslip (external_id);
