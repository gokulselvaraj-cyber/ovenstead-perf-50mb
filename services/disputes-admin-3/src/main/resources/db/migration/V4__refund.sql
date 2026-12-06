CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    region VARCHAR(12),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    note VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    attempts INTEGER,
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_refund_external_id ON disputes.refund (external_id);
CREATE INDEX ix_refund_currency ON disputes.refund (currency);
