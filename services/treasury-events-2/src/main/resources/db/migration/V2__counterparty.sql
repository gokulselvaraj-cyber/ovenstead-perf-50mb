CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    external_id VARCHAR(40),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    channel VARCHAR(12),
    expiry_date DATE,
    product_code VARCHAR(40),
    due_date DATE,
    term INTEGER,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40)
);

CREATE INDEX ix_counterparty_reference ON treasury.counterparty (reference);
CREATE INDEX ix_counterparty_note ON treasury.counterparty (note);
