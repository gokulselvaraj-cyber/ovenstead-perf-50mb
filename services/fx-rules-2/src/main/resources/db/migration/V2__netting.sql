CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    due_date DATE,
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    expiry_date DATE,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    channel VARCHAR(12)
);

CREATE INDEX ix_netting_customer_id ON fx.netting (customer_id);
CREATE INDEX ix_netting_due_date ON fx.netting (due_date);
