CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    account_id VARCHAR(40),
    score INTEGER,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_fx_quote_expiry_date ON fx.fx_quote (expiry_date);
CREATE INDEX ix_fx_quote_due_date ON fx.fx_quote (due_date);
