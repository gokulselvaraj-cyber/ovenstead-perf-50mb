CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    score INTEGER,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    priority INTEGER,
    attempts INTEGER,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_resolution_note ON disputes.resolution (note);
CREATE INDEX ix_resolution_product_code ON disputes.resolution (product_code);
