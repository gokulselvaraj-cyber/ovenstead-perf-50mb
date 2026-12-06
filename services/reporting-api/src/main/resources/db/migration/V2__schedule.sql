CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.schedule (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    effective_date DATE,
    due_date DATE,
    currency VARCHAR(40),
    priority INTEGER,
    score INTEGER,
    external_id VARCHAR(40),
    active BOOLEAN,
    status VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_schedule_customer_id ON reporting.schedule (customer_id);
CREATE INDEX ix_schedule_note ON reporting.schedule (note);
