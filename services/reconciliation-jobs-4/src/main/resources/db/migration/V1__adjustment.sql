CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.adjustment (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    channel VARCHAR(12),
    effective_date DATE,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    score INTEGER,
    status VARCHAR(12),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_adjustment_product_code ON reconciliation.adjustment (product_code);
CREATE INDEX ix_adjustment_note ON reconciliation.adjustment (note);
