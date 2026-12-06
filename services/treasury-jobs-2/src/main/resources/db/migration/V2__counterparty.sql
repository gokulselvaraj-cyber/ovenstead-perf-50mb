CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    term INTEGER,
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    due_date DATE,
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    attempts INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    branch_code VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    channel VARCHAR(12),
    currency VARCHAR(40)
);

CREATE INDEX ix_counterparty_product_code ON treasury.counterparty (product_code);
CREATE INDEX ix_counterparty_customer_id ON treasury.counterparty (customer_id);
