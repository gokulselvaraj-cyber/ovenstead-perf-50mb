CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    external_id VARCHAR(40),
    attempts INTEGER,
    status VARCHAR(12),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_deduction_product_code ON payroll.deduction (product_code);
CREATE INDEX ix_deduction_effective_date ON payroll.deduction (effective_date);
