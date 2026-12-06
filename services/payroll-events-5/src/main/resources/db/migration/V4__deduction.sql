CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.deduction (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    priority INTEGER,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    external_id VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_deduction_note ON payroll.deduction (note);
CREATE INDEX ix_deduction_product_code ON payroll.deduction (product_code);
