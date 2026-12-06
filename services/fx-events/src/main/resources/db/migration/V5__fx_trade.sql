CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    status VARCHAR(12),
    priority INTEGER,
    account_id VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    due_date DATE,
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_fx_trade_currency ON fx.fx_trade (currency);
CREATE INDEX ix_fx_trade_customer_id ON fx.fx_trade (customer_id);
