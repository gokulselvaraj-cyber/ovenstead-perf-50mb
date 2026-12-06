CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    term INTEGER,
    external_id VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    status VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    priority INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_schedule_reference ON reporting.schedule (reference);
CREATE INDEX ix_schedule_reason_code ON reporting.schedule (reason_code);
