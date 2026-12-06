CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    priority INTEGER,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    term INTEGER,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    account_id VARCHAR(40)
);

CREATE INDEX ix_fx_quote_due_date ON fx.fx_quote (due_date);
CREATE INDEX ix_fx_quote_customer_id ON fx.fx_quote (customer_id);
