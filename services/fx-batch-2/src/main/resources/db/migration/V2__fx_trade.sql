CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    priority INTEGER,
    expiry_date DATE,
    reason_code VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    attempts INTEGER,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_fx_trade_external_id ON fx.fx_trade (external_id);
CREATE INDEX ix_fx_trade_product_code ON fx.fx_trade (product_code);
