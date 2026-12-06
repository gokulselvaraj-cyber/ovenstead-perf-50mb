CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    attempts INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    score INTEGER,
    product_code VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_counterparty_note ON treasury.counterparty (note);
CREATE INDEX ix_counterparty_external_id ON treasury.counterparty (external_id);
