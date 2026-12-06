CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    expiry_date DATE,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    effective_date DATE,
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    attempts INTEGER,
    due_date DATE,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_fx_quote_reference ON fx.fx_quote (reference);
CREATE INDEX ix_fx_quote_branch_code ON fx.fx_quote (branch_code);
