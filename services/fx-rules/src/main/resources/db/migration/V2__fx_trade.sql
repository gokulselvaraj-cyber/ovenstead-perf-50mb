CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    score INTEGER,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    attempts INTEGER,
    channel VARCHAR(12),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_fx_trade_account_id ON fx.fx_trade (account_id);
CREATE INDEX ix_fx_trade_expiry_date ON fx.fx_trade (expiry_date);
