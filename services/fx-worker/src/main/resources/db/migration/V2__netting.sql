CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    approved_by VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    account_id VARCHAR(40),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    currency VARCHAR(40),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    note VARCHAR(40),
    customer_id VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_netting_approved_by ON fx.netting (approved_by);
CREATE INDEX ix_netting_account_id ON fx.netting (account_id);
