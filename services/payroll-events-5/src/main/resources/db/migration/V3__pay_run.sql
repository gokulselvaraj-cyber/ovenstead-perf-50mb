CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    region VARCHAR(12),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_pay_run_note ON payroll.pay_run (note);
CREATE INDEX ix_pay_run_customer_id ON payroll.pay_run (customer_id);
