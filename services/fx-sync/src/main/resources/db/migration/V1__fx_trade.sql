CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    score INTEGER,
    currency VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    account_id VARCHAR(40)
);

CREATE INDEX ix_fx_trade_note ON fx.fx_trade (note);
CREATE INDEX ix_fx_trade_approved_by ON fx.fx_trade (approved_by);
