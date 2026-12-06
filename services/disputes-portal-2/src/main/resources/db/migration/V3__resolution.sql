CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    attempts INTEGER,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    currency VARCHAR(40),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    active BOOLEAN,
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    priority INTEGER,
    region VARCHAR(12),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12)
);

CREATE INDEX ix_resolution_reason_code ON disputes.resolution (reason_code);
CREATE INDEX ix_resolution_account_id ON disputes.resolution (account_id);
