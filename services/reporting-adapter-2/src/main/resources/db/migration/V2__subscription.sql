CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    product_code VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    due_date DATE,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    risk_band VARCHAR(12),
    expiry_date DATE,
    status VARCHAR(12),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    attempts INTEGER,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_subscription_product_code ON reporting.subscription (product_code);
CREATE INDEX ix_subscription_currency ON reporting.subscription (currency);
