CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    score INTEGER,
    status VARCHAR(12),
    due_date DATE,
    reference VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_currency_pair_reason_code ON fx.currency_pair (reason_code);
CREATE INDEX ix_currency_pair_product_code ON fx.currency_pair (product_code);
