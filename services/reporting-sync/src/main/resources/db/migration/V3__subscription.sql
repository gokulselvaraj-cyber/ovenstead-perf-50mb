CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    channel VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    priority INTEGER,
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    expiry_date DATE,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_subscription_external_id ON reporting.subscription (external_id);
CREATE INDEX ix_subscription_currency ON reporting.subscription (currency);
