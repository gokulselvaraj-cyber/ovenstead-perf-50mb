CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    effective_date DATE,
    score INTEGER,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    term INTEGER
);

CREATE INDEX ix_netting_effective_date ON fx.netting (effective_date);
CREATE INDEX ix_netting_branch_code ON fx.netting (branch_code);
