CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    effective_date DATE,
    attempts INTEGER,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    priority INTEGER,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    note VARCHAR(40)
);

CREATE INDEX ix_deduction_approved_by ON payroll.deduction (approved_by);
CREATE INDEX ix_deduction_expiry_date ON payroll.deduction (expiry_date);
