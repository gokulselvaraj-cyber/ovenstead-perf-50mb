CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    product_code VARCHAR(40),
    due_date DATE,
    external_id VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_schedule_reason_code ON reporting.schedule (reason_code);
CREATE INDEX ix_schedule_currency ON reporting.schedule (currency);
