CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    product_code VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    due_date DATE,
    attempts INTEGER,
    priority INTEGER,
    active BOOLEAN,
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_fx_quote_reference ON fx.fx_quote (reference);
CREATE INDEX ix_fx_quote_reason_code ON fx.fx_quote (reason_code);
