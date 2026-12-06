CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    external_id VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    currency VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    priority INTEGER
);

CREATE INDEX ix_currency_pair_external_id ON fx.currency_pair (external_id);
CREATE INDEX ix_currency_pair_customer_id ON fx.currency_pair (customer_id);
