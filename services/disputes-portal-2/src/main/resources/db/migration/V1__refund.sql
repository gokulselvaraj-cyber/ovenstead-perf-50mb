CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    score INTEGER,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    priority INTEGER,
    external_id VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    region VARCHAR(12),
    attempts INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_refund_customer_id ON disputes.refund (customer_id);
CREATE INDEX ix_refund_reason_code ON disputes.refund (reason_code);
