CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    active BOOLEAN,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    expiry_date DATE,
    attempts INTEGER,
    region VARCHAR(12),
    effective_date DATE,
    customer_id VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_refund_product_code ON disputes.refund (product_code);
CREATE INDEX ix_refund_reference ON disputes.refund (reference);
