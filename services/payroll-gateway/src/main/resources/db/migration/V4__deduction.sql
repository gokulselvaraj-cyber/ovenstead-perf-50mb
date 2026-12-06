CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    score INTEGER,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    effective_date DATE,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_deduction_effective_date ON payroll.deduction (effective_date);
CREATE INDEX ix_deduction_customer_id ON payroll.deduction (customer_id);
