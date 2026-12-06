CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.confirmation (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    term INTEGER,
    note VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    reference VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    external_id VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_confirmation_branch_code ON fx.confirmation (branch_code);
CREATE INDEX ix_confirmation_currency ON fx.confirmation (currency);
