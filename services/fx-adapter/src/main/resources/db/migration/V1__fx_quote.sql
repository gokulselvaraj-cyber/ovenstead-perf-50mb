CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    approved_by VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    customer_id VARCHAR(40),
    expiry_date DATE,
    term INTEGER,
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    priority INTEGER,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_fx_quote_external_id ON fx.fx_quote (external_id);
CREATE INDEX ix_fx_quote_product_code ON fx.fx_quote (product_code);
