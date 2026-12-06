CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    priority INTEGER,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    score INTEGER,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    active BOOLEAN
);

CREATE INDEX ix_schedule_product_code ON reporting.schedule (product_code);
CREATE INDEX ix_schedule_note ON reporting.schedule (note);
