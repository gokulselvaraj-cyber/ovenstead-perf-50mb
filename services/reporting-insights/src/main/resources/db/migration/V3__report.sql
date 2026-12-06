CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    channel VARCHAR(12),
    priority INTEGER,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    note VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    score INTEGER
);

CREATE INDEX ix_report_external_id ON reporting.report (external_id);
CREATE INDEX ix_report_expiry_date ON reporting.report (expiry_date);
