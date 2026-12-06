CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    priority INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    term INTEGER,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    expiry_date DATE,
    reference VARCHAR(40)
);

CREATE INDEX ix_netting_effective_date ON fx.netting (effective_date);
CREATE INDEX ix_netting_approved_by ON fx.netting (approved_by);
