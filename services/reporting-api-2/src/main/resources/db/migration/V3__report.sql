CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    expiry_date DATE,
    customer_id VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    reference VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    score INTEGER,
    active BOOLEAN,
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    term INTEGER,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    effective_date DATE,
    attempts INTEGER,
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_report_approved_by ON reporting.report (approved_by);
CREATE INDEX ix_report_expiry_date ON reporting.report (expiry_date);
