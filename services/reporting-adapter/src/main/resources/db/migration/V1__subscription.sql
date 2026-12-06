CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    note VARCHAR(40),
    score INTEGER,
    term INTEGER,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    due_date DATE,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    account_id VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_subscription_reason_code ON reporting.subscription (reason_code);
CREATE INDEX ix_subscription_approved_by ON reporting.subscription (approved_by);
