CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.report (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    priority INTEGER,
    term INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    active BOOLEAN,
    reference VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER,
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12)
);

CREATE INDEX ix_report_customer_id ON reporting.report (customer_id);
CREATE INDEX ix_report_due_date ON reporting.report (due_date);
