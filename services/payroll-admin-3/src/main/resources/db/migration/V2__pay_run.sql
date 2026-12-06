CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    due_date DATE,
    term INTEGER,
    amount NUMERIC(14,2),
    effective_date DATE,
    score INTEGER,
    account_id VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    expiry_date DATE,
    note VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12)
);

CREATE INDEX ix_pay_run_due_date ON payroll.pay_run (due_date);
CREATE INDEX ix_pay_run_effective_date ON payroll.pay_run (effective_date);
