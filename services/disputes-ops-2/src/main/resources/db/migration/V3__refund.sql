CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    term INTEGER,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE
);

CREATE INDEX ix_refund_external_id ON disputes.refund (external_id);
CREATE INDEX ix_refund_account_id ON disputes.refund (account_id);
