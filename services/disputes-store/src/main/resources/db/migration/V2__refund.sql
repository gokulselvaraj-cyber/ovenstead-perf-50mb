CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    attempts INTEGER,
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    effective_date DATE,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    score INTEGER,
    expiry_date DATE,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    term INTEGER,
    note VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_refund_reference ON disputes.refund (reference);
CREATE INDEX ix_refund_branch_code ON disputes.refund (branch_code);
