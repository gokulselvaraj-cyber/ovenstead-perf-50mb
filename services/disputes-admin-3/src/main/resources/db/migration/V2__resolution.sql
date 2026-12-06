CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    region VARCHAR(12),
    active BOOLEAN,
    approved_by VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    term INTEGER,
    status VARCHAR(12),
    account_id VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_resolution_customer_id ON disputes.resolution (customer_id);
CREATE INDEX ix_resolution_reference ON disputes.resolution (reference);
