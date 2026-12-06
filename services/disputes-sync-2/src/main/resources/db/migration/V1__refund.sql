CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    note VARCHAR(40),
    effective_date DATE,
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER,
    product_code VARCHAR(40),
    active BOOLEAN,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    external_id VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40)
);

CREATE INDEX ix_refund_currency ON disputes.refund (currency);
CREATE INDEX ix_refund_reason_code ON disputes.refund (reason_code);
