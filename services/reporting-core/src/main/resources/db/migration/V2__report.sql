CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    active BOOLEAN,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    expiry_date DATE,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    effective_date DATE,
    attempts INTEGER,
    note VARCHAR(40),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    channel VARCHAR(12)
);

CREATE INDEX ix_report_due_date ON reporting.report (due_date);
CREATE INDEX ix_report_customer_id ON reporting.report (customer_id);
