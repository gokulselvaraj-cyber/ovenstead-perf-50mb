CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    effective_date DATE,
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    term INTEGER,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    note VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    approved_by VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_fx_trade_effective_date ON fx.fx_trade (effective_date);
CREATE INDEX ix_fx_trade_reference ON fx.fx_trade (reference);
