CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    status VARCHAR(12),
    effective_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    product_code VARCHAR(40),
    priority INTEGER,
    score INTEGER,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40)
);

CREATE INDEX ix_pay_run_currency ON payroll.pay_run (currency);
CREATE INDEX ix_pay_run_branch_code ON payroll.pay_run (branch_code);
