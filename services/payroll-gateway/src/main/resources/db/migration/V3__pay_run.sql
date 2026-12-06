CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    account_id VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    approved_by VARCHAR(40),
    priority INTEGER,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12)
);

CREATE INDEX ix_pay_run_expiry_date ON payroll.pay_run (expiry_date);
CREATE INDEX ix_pay_run_currency ON payroll.pay_run (currency);
