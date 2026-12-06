CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    expiry_date DATE,
    effective_date DATE,
    external_id VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    reference VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    region VARCHAR(12),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_currency_pair_customer_id ON fx.currency_pair (customer_id);
CREATE INDEX ix_currency_pair_account_id ON fx.currency_pair (account_id);
