CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    term INTEGER,
    currency VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    due_date DATE,
    external_id VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    active BOOLEAN,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_fx_trade_currency ON fx.fx_trade (currency);
CREATE INDEX ix_fx_trade_reason_code ON fx.fx_trade (reason_code);
