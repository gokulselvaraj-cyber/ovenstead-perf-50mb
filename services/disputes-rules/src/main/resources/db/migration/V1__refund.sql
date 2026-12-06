CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    expiry_date DATE,
    amount NUMERIC(14,2),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    account_id VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    effective_date DATE,
    external_id VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE
);

CREATE INDEX ix_refund_expiry_date ON disputes.refund (expiry_date);
CREATE INDEX ix_refund_product_code ON disputes.refund (product_code);
