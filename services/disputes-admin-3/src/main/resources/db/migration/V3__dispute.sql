CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    active BOOLEAN,
    due_date DATE,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    region VARCHAR(12),
    expiry_date DATE,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    effective_date DATE,
    score INTEGER,
    reference VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER
);

CREATE INDEX ix_dispute_note ON disputes.dispute (note);
CREATE INDEX ix_dispute_due_date ON disputes.dispute (due_date);
