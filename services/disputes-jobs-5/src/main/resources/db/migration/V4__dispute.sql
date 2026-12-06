CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    region VARCHAR(12),
    active BOOLEAN,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12)
);

CREATE INDEX ix_dispute_reason_code ON disputes.dispute (reason_code);
CREATE INDEX ix_dispute_customer_id ON disputes.dispute (customer_id);
