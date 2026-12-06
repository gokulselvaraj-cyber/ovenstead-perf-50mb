CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    expiry_date DATE,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    note VARCHAR(40),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    term INTEGER
);

CREATE INDEX ix_payslip_branch_code ON payroll.payslip (branch_code);
CREATE INDEX ix_payslip_reason_code ON payroll.payslip (reason_code);
