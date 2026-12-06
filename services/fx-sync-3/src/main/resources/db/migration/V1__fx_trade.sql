CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    due_date DATE,
    reference VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    active BOOLEAN,
    term INTEGER,
    channel VARCHAR(12),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    region VARCHAR(12),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40)
);

CREATE INDEX ix_fx_trade_branch_code ON fx.fx_trade (branch_code);
CREATE INDEX ix_fx_trade_external_id ON fx.fx_trade (external_id);
