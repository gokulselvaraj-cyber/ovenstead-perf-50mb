CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    due_date DATE,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    expiry_date DATE,
    external_id VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    priority INTEGER,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    attempts INTEGER,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    currency VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_pay_run_effective_date ON payroll.pay_run (effective_date);
CREATE INDEX ix_pay_run_due_date ON payroll.pay_run (due_date);
