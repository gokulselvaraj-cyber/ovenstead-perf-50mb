CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.adjustment (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    note VARCHAR(40),
    attempts INTEGER,
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    score INTEGER,
    term INTEGER,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    currency VARCHAR(40),
    active BOOLEAN,
    customer_id VARCHAR(40),
    status VARCHAR(12)
);

CREATE INDEX ix_adjustment_expiry_date ON reconciliation.adjustment (expiry_date);
CREATE INDEX ix_adjustment_approved_by ON reconciliation.adjustment (approved_by);
