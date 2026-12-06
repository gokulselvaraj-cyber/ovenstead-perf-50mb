CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    term INTEGER,
    score INTEGER,
    attempts INTEGER,
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    external_id VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    priority INTEGER
);

CREATE INDEX ix_payslip_reference ON payroll.payslip (reference);
CREATE INDEX ix_payslip_reason_code ON payroll.payslip (reason_code);
