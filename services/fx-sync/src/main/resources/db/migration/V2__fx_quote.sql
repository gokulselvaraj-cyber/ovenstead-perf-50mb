CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    product_code VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    reason_code VARCHAR(40),
    priority INTEGER,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    active BOOLEAN,
    branch_code VARCHAR(40),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_fx_quote_note ON fx.fx_quote (note);
CREATE INDEX ix_fx_quote_external_id ON fx.fx_quote (external_id);
