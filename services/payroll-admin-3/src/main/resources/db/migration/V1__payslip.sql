CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    attempts INTEGER,
    status VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    note VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    channel VARCHAR(12),
    due_date DATE,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_payslip_external_id ON payroll.payslip (external_id);
CREATE INDEX ix_payslip_reference ON payroll.payslip (reference);
