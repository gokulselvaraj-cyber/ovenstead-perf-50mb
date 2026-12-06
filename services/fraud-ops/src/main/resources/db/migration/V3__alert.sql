CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.alert (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    score INTEGER,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    region VARCHAR(12),
    expiry_date DATE,
    approved_by VARCHAR(40),
    term INTEGER,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    status VARCHAR(12),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40)
);

CREATE INDEX ix_alert_account_id ON fraud.alert (account_id);
CREATE INDEX ix_alert_currency ON fraud.alert (currency);
