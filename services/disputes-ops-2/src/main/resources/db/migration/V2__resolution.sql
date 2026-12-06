CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    due_date DATE,
    attempts INTEGER,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    priority INTEGER,
    external_id VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    term INTEGER,
    region VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_resolution_branch_code ON disputes.resolution (branch_code);
CREATE INDEX ix_resolution_account_id ON disputes.resolution (account_id);
