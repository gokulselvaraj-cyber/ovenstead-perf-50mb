CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    channel VARCHAR(12),
    active BOOLEAN,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    region VARCHAR(12)
);

CREATE INDEX ix_counterparty_currency ON treasury.counterparty (currency);
CREATE INDEX ix_counterparty_product_code ON treasury.counterparty (product_code);
