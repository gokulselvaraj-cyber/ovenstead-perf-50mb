CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    due_date DATE,
    channel VARCHAR(12),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    attempts INTEGER,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    currency VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_deduction_approved_by ON payroll.deduction (approved_by);
CREATE INDEX ix_deduction_branch_code ON payroll.deduction (branch_code);
