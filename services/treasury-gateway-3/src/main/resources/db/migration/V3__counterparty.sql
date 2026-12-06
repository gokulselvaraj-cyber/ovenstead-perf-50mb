CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    status VARCHAR(12),
    expiry_date DATE,
    external_id VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    region VARCHAR(12),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_counterparty_currency ON treasury.counterparty (currency);
CREATE INDEX ix_counterparty_product_code ON treasury.counterparty (product_code);
