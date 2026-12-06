CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    status VARCHAR(12),
    reference VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    attempts INTEGER
);

CREATE INDEX ix_currency_pair_product_code ON fx.currency_pair (product_code);
CREATE INDEX ix_currency_pair_expiry_date ON fx.currency_pair (expiry_date);
