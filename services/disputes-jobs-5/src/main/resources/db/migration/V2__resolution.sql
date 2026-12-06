CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    note VARCHAR(40),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    term INTEGER,
    priority INTEGER,
    attempts INTEGER,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    customer_id VARCHAR(40),
    due_date DATE,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40)
);

CREATE INDEX ix_resolution_currency ON disputes.resolution (currency);
CREATE INDEX ix_resolution_note ON disputes.resolution (note);
