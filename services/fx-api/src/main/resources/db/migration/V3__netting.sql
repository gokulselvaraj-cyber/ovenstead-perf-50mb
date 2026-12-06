CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    currency VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    due_date DATE,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    term INTEGER,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    reason_code VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    score INTEGER
);

CREATE INDEX ix_netting_product_code ON fx.netting (product_code);
CREATE INDEX ix_netting_note ON fx.netting (note);
