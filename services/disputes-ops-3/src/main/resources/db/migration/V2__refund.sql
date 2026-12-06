CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    attempts INTEGER,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    score INTEGER,
    effective_date DATE,
    due_date DATE,
    active BOOLEAN,
    external_id VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_refund_reason_code ON disputes.refund (reason_code);
CREATE INDEX ix_refund_product_code ON disputes.refund (product_code);
