CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    score INTEGER,
    term INTEGER,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_payslip_product_code ON payroll.payslip (product_code);
CREATE INDEX ix_payslip_effective_date ON payroll.payslip (effective_date);
