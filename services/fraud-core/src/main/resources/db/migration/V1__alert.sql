CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.alert (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    reference VARCHAR(40),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    expiry_date DATE,
    attempts INTEGER,
    reason_code VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    term INTEGER,
    branch_code VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_alert_approved_by ON fraud.alert (approved_by);
CREATE INDEX ix_alert_customer_id ON fraud.alert (customer_id);
