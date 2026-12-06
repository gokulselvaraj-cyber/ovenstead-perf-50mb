CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    channel VARCHAR(12),
    effective_date DATE,
    score INTEGER,
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    branch_code VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    active BOOLEAN
);

CREATE INDEX ix_currency_pair_effective_date ON fx.currency_pair (effective_date);
CREATE INDEX ix_currency_pair_product_code ON fx.currency_pair (product_code);
