CREATE SCHEMA IF NOT EXISTS disputes;

CREATE TABLE disputes.resolution (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    effective_date DATE,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    expiry_date DATE,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    score INTEGER,
    due_date DATE,
    attempts INTEGER,
    amount NUMERIC(14,2),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    note VARCHAR(40)
);

CREATE INDEX ix_resolution_product_code ON disputes.resolution (product_code);
CREATE INDEX ix_resolution_customer_id ON disputes.resolution (customer_id);
