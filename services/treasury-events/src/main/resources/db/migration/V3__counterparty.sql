CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    effective_date DATE,
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    reference VARCHAR(40),
    expiry_date DATE,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    note VARCHAR(40),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    active BOOLEAN,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_counterparty_customer_id ON treasury.counterparty (customer_id);
CREATE INDEX ix_counterparty_currency ON treasury.counterparty (currency);
