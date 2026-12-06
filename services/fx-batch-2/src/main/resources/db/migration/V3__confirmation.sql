CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.confirmation (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    term INTEGER,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    status VARCHAR(12),
    note VARCHAR(40),
    effective_date DATE,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_confirmation_product_code ON fx.confirmation (product_code);
CREATE INDEX ix_confirmation_due_date ON fx.confirmation (due_date);
