CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    effective_date DATE,
    region VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_subscription_external_id ON reporting.subscription (external_id);
CREATE INDEX ix_subscription_product_code ON reporting.subscription (product_code);
