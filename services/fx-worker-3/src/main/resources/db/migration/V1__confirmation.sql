CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.confirmation (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    priority INTEGER,
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    expiry_date DATE,
    channel VARCHAR(12),
    term INTEGER,
    reference VARCHAR(40),
    note VARCHAR(40),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    effective_date DATE,
    due_date DATE,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_confirmation_currency ON fx.confirmation (currency);
CREATE INDEX ix_confirmation_reason_code ON fx.confirmation (reason_code);
