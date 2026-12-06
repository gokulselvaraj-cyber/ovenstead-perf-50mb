CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    score INTEGER,
    priority INTEGER,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    term INTEGER,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    external_id VARCHAR(40)
);

CREATE INDEX ix_counterparty_product_code ON treasury.counterparty (product_code);
CREATE INDEX ix_counterparty_due_date ON treasury.counterparty (due_date);
