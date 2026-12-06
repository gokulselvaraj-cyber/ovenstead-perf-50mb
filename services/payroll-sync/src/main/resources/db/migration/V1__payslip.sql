CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.payslip (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    score INTEGER,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    attempts INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    region VARCHAR(12),
    effective_date DATE,
    due_date DATE,
    status VARCHAR(12),
    product_code VARCHAR(40),
    expiry_date DATE,
    note VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_payslip_account_id ON payroll.payslip (account_id);
CREATE INDEX ix_payslip_customer_id ON payroll.payslip (customer_id);
