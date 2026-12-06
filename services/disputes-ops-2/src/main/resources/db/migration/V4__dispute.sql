CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.dispute (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    term INTEGER,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    priority INTEGER,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    due_date DATE,
    external_id VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    score INTEGER,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_dispute_reference ON disputes.dispute (reference);
CREATE INDEX ix_dispute_account_id ON disputes.dispute (account_id);
