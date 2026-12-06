CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.adjustment (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    expiry_date DATE,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    reference VARCHAR(40),
    status VARCHAR(12),
    effective_date DATE,
    priority INTEGER,
    term INTEGER,
    account_id VARCHAR(40),
    channel VARCHAR(12),
    note VARCHAR(40),
    score INTEGER,
    external_id VARCHAR(40),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_adjustment_product_code ON reconciliation.adjustment (product_code);
CREATE INDEX ix_adjustment_currency ON reconciliation.adjustment (currency);
