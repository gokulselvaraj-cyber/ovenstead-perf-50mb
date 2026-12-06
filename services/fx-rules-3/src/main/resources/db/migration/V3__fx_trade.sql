CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    risk_band VARCHAR(12),
    attempts INTEGER,
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_fx_trade_account_id ON fx.fx_trade (account_id);
CREATE INDEX ix_fx_trade_currency ON fx.fx_trade (currency);
