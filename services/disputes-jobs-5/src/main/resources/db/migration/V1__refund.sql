CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.refund (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    due_date DATE,
    attempts INTEGER,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    score INTEGER,
    term INTEGER,
    account_id VARCHAR(40),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    external_id VARCHAR(40)
);

CREATE INDEX ix_refund_branch_code ON disputes.refund (branch_code);
CREATE INDEX ix_refund_product_code ON disputes.refund (product_code);
