CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    due_date DATE,
    attempts INTEGER,
    channel VARCHAR(12),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_counterparty_currency ON treasury.counterparty (currency);
CREATE INDEX ix_counterparty_due_date ON treasury.counterparty (due_date);
