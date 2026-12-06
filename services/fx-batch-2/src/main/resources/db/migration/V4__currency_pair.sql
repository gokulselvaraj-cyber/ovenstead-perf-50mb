CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_currency_pair_reference ON fx.currency_pair (reference);
CREATE INDEX ix_currency_pair_product_code ON fx.currency_pair (product_code);
