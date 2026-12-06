CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    term INTEGER,
    score INTEGER,
    currency VARCHAR(40),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    effective_date DATE,
    expiry_date DATE,
    approved_by VARCHAR(40),
    priority INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_fx_quote_product_code ON fx.fx_quote (product_code);
CREATE INDEX ix_fx_quote_due_date ON fx.fx_quote (due_date);
