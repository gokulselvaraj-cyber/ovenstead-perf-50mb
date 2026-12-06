CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    channel VARCHAR(12),
    expiry_date DATE,
    note VARCHAR(40),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    term INTEGER,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    score INTEGER,
    region VARCHAR(12)
);

CREATE INDEX ix_counterparty_effective_date ON treasury.counterparty (effective_date);
CREATE INDEX ix_counterparty_external_id ON treasury.counterparty (external_id);
