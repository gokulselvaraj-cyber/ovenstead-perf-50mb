CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    term INTEGER,
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    account_id VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    effective_date DATE,
    score INTEGER,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_schedule_currency ON reporting.schedule (currency);
CREATE INDEX ix_schedule_due_date ON reporting.schedule (due_date);
