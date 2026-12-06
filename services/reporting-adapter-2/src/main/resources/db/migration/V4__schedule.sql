CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    active BOOLEAN,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    term INTEGER,
    score INTEGER,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    expiry_date DATE,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    reference VARCHAR(40)
);

CREATE INDEX ix_schedule_effective_date ON reporting.schedule (effective_date);
CREATE INDEX ix_schedule_external_id ON reporting.schedule (external_id);
