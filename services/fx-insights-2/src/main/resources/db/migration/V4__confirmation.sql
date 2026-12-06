CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.confirmation (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    status VARCHAR(12),
    expiry_date DATE,
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    region VARCHAR(12),
    term INTEGER,
    active BOOLEAN,
    priority INTEGER,
    note VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_confirmation_approved_by ON fx.confirmation (approved_by);
CREATE INDEX ix_confirmation_external_id ON fx.confirmation (external_id);
