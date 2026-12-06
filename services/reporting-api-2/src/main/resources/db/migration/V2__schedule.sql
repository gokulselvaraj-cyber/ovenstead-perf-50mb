CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    expiry_date DATE,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    score INTEGER,
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    currency VARCHAR(40)
);

CREATE INDEX ix_schedule_expiry_date ON reporting.schedule (expiry_date);
CREATE INDEX ix_schedule_account_id ON reporting.schedule (account_id);
