CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.alert (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    status VARCHAR(12),
    term INTEGER,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    attempts INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    score INTEGER,
    priority INTEGER,
    active BOOLEAN,
    branch_code VARCHAR(40)
);

CREATE INDEX ix_alert_external_id ON fraud.alert (external_id);
CREATE INDEX ix_alert_product_code ON fraud.alert (product_code);
