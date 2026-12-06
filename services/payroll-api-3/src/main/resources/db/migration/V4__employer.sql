CREATE SCHEMA IF NOT EXISTS payroll;

CREATE TABLE payroll.employer (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    priority INTEGER,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    term INTEGER,
    active BOOLEAN,
    amount NUMERIC(14,2),
    currency VARCHAR(40)
);

CREATE INDEX ix_employer_reason_code ON payroll.employer (reason_code);
CREATE INDEX ix_employer_note ON payroll.employer (note);
