CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.pay_run (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    active BOOLEAN,
    term INTEGER,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    attempts INTEGER,
    priority INTEGER,
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40)
);

CREATE INDEX ix_pay_run_approved_by ON payroll.pay_run (approved_by);
CREATE INDEX ix_pay_run_product_code ON payroll.pay_run (product_code);
