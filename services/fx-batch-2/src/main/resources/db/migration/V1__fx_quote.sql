CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    branch_code VARCHAR(40),
    attempts INTEGER,
    region VARCHAR(12),
    note VARCHAR(40),
    expiry_date DATE,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    effective_date DATE,
    active BOOLEAN,
    currency VARCHAR(40),
    score INTEGER,
    status VARCHAR(12)
);

CREATE INDEX ix_fx_quote_external_id ON fx.fx_quote (external_id);
CREATE INDEX ix_fx_quote_product_code ON fx.fx_quote (product_code);
