CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    active BOOLEAN,
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    note VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_netting_branch_code ON fx.netting (branch_code);
CREATE INDEX ix_netting_effective_date ON fx.netting (effective_date);
