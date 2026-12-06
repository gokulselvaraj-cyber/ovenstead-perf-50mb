CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    priority INTEGER,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    status VARCHAR(12)
);

CREATE INDEX ix_fx_quote_reason_code ON fx.fx_quote (reason_code);
CREATE INDEX ix_fx_quote_note ON fx.fx_quote (note);
