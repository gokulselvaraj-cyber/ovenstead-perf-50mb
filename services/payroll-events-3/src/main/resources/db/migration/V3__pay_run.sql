CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    note VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12),
    region VARCHAR(12),
    due_date DATE,
    expiry_date DATE,
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    priority INTEGER,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    term INTEGER,
    status VARCHAR(12),
    risk_band VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_pay_run_currency ON payroll.pay_run (currency);
CREATE INDEX ix_pay_run_branch_code ON payroll.pay_run (branch_code);
