CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.counterparty (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    note VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    amount NUMERIC(14,2),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    reason_code VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    term INTEGER
);

CREATE INDEX ix_counterparty_approved_by ON treasury.counterparty (approved_by);
CREATE INDEX ix_counterparty_due_date ON treasury.counterparty (due_date);
