CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    due_date DATE,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    score INTEGER,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12)
);

CREATE INDEX ix_currency_pair_currency ON fx.currency_pair (currency);
CREATE INDEX ix_currency_pair_effective_date ON fx.currency_pair (effective_date);
