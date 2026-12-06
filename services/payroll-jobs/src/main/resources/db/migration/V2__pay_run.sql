CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    effective_date DATE,
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    active BOOLEAN,
    status VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_pay_run_note ON payroll.pay_run (note);
CREATE INDEX ix_pay_run_effective_date ON payroll.pay_run (effective_date);
