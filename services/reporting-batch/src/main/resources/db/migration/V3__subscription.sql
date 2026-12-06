CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    score INTEGER,
    effective_date DATE,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    active BOOLEAN,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    status VARCHAR(12)
);

CREATE INDEX ix_subscription_note ON reporting.subscription (note);
CREATE INDEX ix_subscription_effective_date ON reporting.subscription (effective_date);
