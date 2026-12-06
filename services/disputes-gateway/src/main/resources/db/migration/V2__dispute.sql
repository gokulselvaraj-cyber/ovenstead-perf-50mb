CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    expiry_date DATE,
    term INTEGER,
    effective_date DATE,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    channel VARCHAR(12),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    region VARCHAR(12),
    product_code VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_dispute_approved_by ON disputes.dispute (approved_by);
CREATE INDEX ix_dispute_customer_id ON disputes.dispute (customer_id);
