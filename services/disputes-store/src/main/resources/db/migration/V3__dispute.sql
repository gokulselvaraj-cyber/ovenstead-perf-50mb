CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    active BOOLEAN,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    due_date DATE,
    score INTEGER,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    note VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    account_id VARCHAR(40)
);

CREATE INDEX ix_dispute_branch_code ON disputes.dispute (branch_code);
CREATE INDEX ix_dispute_reason_code ON disputes.dispute (reason_code);
