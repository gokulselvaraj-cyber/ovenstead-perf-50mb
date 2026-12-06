CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    amount NUMERIC(14,2),
    due_date DATE,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    score INTEGER,
    attempts INTEGER,
    approved_by VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_deduction_customer_id ON payroll.deduction (customer_id);
CREATE INDEX ix_deduction_reason_code ON payroll.deduction (reason_code);
