CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    note VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    reference VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    expiry_date DATE,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_counterparty_note ON treasury.counterparty (note);
CREATE INDEX ix_counterparty_reference ON treasury.counterparty (reference);
