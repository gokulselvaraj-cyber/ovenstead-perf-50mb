CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    term INTEGER,
    effective_date DATE,
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    product_code VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    due_date DATE
);

CREATE INDEX ix_report_effective_date ON reporting.report (effective_date);
CREATE INDEX ix_report_account_id ON reporting.report (account_id);
