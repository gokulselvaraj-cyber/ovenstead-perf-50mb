CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.adjustment (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    term INTEGER,
    active BOOLEAN,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    attempts INTEGER,
    effective_date DATE,
    priority INTEGER,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40)
);

CREATE INDEX ix_adjustment_approved_by ON reconciliation.adjustment (approved_by);
CREATE INDEX ix_adjustment_customer_id ON reconciliation.adjustment (customer_id);
