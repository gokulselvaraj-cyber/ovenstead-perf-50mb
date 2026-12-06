CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    score INTEGER,
    reference VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_pay_run_branch_code ON payroll.pay_run (branch_code);
CREATE INDEX ix_pay_run_effective_date ON payroll.pay_run (effective_date);
