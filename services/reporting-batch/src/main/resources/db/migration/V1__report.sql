CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    due_date DATE,
    score INTEGER,
    expiry_date DATE,
    attempts INTEGER,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    customer_id VARCHAR(40),
    term INTEGER,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_report_account_id ON reporting.report (account_id);
CREATE INDEX ix_report_reference ON reporting.report (reference);
