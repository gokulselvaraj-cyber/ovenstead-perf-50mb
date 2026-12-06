CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    currency VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    active BOOLEAN,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    note VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    channel VARCHAR(12)
);

CREATE INDEX ix_report_external_id ON reporting.report (external_id);
CREATE INDEX ix_report_product_code ON reporting.report (product_code);
