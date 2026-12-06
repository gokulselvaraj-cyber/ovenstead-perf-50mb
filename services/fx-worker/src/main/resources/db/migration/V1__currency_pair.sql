CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    priority INTEGER,
    external_id VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_currency_pair_reference ON fx.currency_pair (reference);
CREATE INDEX ix_currency_pair_product_code ON fx.currency_pair (product_code);
