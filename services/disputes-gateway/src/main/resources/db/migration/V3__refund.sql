CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE,
    term INTEGER,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    score INTEGER,
    note VARCHAR(40),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    due_date DATE,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12)
);

CREATE INDEX ix_refund_account_id ON disputes.refund (account_id);
CREATE INDEX ix_refund_reason_code ON disputes.refund (reason_code);
