CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    expiry_date DATE,
    product_code VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    status VARCHAR(12),
    attempts INTEGER,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_fx_quote_reason_code ON fx.fx_quote (reason_code);
CREATE INDEX ix_fx_quote_approved_by ON fx.fx_quote (approved_by);
