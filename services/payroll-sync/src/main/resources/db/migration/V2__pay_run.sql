CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    due_date DATE,
    expiry_date DATE,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    status VARCHAR(12),
    active BOOLEAN,
    effective_date DATE,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    score INTEGER,
    term INTEGER,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_pay_run_branch_code ON payroll.pay_run (branch_code);
CREATE INDEX ix_pay_run_due_date ON payroll.pay_run (due_date);
