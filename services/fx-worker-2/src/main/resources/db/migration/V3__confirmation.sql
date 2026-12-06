CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.confirmation (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    expiry_date DATE,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    priority INTEGER,
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    active BOOLEAN,
    currency VARCHAR(40),
    reference VARCHAR(40)
);

CREATE INDEX ix_confirmation_expiry_date ON fx.confirmation (expiry_date);
CREATE INDEX ix_confirmation_approved_by ON fx.confirmation (approved_by);
