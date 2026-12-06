CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    term INTEGER,
    account_id VARCHAR(40),
    priority INTEGER,
    attempts INTEGER,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    score INTEGER,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    expiry_date DATE,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_fx_trade_customer_id ON fx.fx_trade (customer_id);
CREATE INDEX ix_fx_trade_account_id ON fx.fx_trade (account_id);
