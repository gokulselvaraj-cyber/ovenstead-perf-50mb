CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    status VARCHAR(12),
    active BOOLEAN,
    score INTEGER,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    currency VARCHAR(40),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    due_date DATE,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_counterparty_account_id ON treasury.counterparty (account_id);
CREATE INDEX ix_counterparty_customer_id ON treasury.counterparty (customer_id);
