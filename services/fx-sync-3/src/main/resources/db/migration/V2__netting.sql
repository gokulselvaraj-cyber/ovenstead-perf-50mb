CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    expiry_date DATE,
    note VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    product_code VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_netting_reference ON fx.netting (reference);
CREATE INDEX ix_netting_external_id ON fx.netting (external_id);
