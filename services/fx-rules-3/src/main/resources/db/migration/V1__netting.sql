CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    effective_date DATE,
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    attempts INTEGER,
    term INTEGER,
    active BOOLEAN,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    score INTEGER,
    created_at TIMESTAMPTZ,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    expiry_date DATE
);

CREATE INDEX ix_netting_effective_date ON fx.netting (effective_date);
CREATE INDEX ix_netting_account_id ON fx.netting (account_id);
