CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    term INTEGER,
    external_id VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    account_id VARCHAR(40),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    channel VARCHAR(12),
    active BOOLEAN,
    product_code VARCHAR(40)
);

CREATE INDEX ix_currency_pair_currency ON fx.currency_pair (currency);
CREATE INDEX ix_currency_pair_reason_code ON fx.currency_pair (reason_code);
