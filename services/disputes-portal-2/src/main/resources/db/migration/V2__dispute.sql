CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    reference VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    expiry_date DATE,
    score INTEGER,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    product_code VARCHAR(40),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    account_id VARCHAR(40)
);

CREATE INDEX ix_dispute_branch_code ON disputes.dispute (branch_code);
CREATE INDEX ix_dispute_customer_id ON disputes.dispute (customer_id);
