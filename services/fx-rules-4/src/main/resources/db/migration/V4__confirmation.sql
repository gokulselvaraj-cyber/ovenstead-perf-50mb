CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.confirmation (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    due_date DATE,
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    term INTEGER,
    active BOOLEAN,
    priority INTEGER,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    effective_date DATE,
    customer_id VARCHAR(40),
    score INTEGER,
    currency VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_confirmation_external_id ON fx.confirmation (external_id);
CREATE INDEX ix_confirmation_reference ON fx.confirmation (reference);
