CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    external_id VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    due_date DATE,
    product_code VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_payslip_external_id ON payroll.payslip (external_id);
CREATE INDEX ix_payslip_effective_date ON payroll.payslip (effective_date);
