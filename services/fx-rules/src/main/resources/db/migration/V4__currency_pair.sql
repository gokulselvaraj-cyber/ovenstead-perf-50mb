CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    reference VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    priority INTEGER,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40)
);

CREATE INDEX ix_currency_pair_currency ON fx.currency_pair (currency);
CREATE INDEX ix_currency_pair_reason_code ON fx.currency_pair (reason_code);
