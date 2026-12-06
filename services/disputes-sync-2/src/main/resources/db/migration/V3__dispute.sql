CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    channel VARCHAR(12),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    score INTEGER,
    note VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    active BOOLEAN,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_dispute_due_date ON disputes.dispute (due_date);
CREATE INDEX ix_dispute_branch_code ON disputes.dispute (branch_code);
