CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    product_code VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    external_id VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    account_id VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    currency VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_currency_pair_product_code ON fx.currency_pair (product_code);
CREATE INDEX ix_currency_pair_expiry_date ON fx.currency_pair (expiry_date);
