CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    currency VARCHAR(40),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    score INTEGER,
    channel VARCHAR(12),
    priority INTEGER,
    attempts INTEGER,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    region VARCHAR(12),
    effective_date DATE,
    due_date DATE,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_dispute_product_code ON disputes.dispute (product_code);
CREATE INDEX ix_dispute_approved_by ON disputes.dispute (approved_by);
