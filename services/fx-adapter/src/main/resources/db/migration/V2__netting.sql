CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    effective_date DATE,
    external_id VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    term INTEGER,
    account_id VARCHAR(40),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_netting_branch_code ON fx.netting (branch_code);
CREATE INDEX ix_netting_expiry_date ON fx.netting (expiry_date);
