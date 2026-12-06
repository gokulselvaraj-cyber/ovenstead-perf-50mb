CREATE SCHEMA IF NOT EXISTS reporting;

CREATE TABLE reporting.subscription (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    active BOOLEAN,
    score INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40),
    note VARCHAR(40),
    expiry_date DATE,
    reference VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    effective_date DATE,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_subscription_account_id ON reporting.subscription (account_id);
CREATE INDEX ix_subscription_note ON reporting.subscription (note);
