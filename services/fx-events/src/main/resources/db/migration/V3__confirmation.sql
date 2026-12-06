CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.confirmation (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE,
    term INTEGER,
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    region VARCHAR(12),
    score INTEGER,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_confirmation_currency ON fx.confirmation (currency);
CREATE INDEX ix_confirmation_branch_code ON fx.confirmation (branch_code);
