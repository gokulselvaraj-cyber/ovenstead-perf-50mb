CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    effective_date DATE,
    attempts INTEGER,
    priority INTEGER,
    status VARCHAR(12),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    due_date DATE,
    note VARCHAR(40),
    product_code VARCHAR(40),
    term INTEGER,
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_queue_customer_id ON branch.queue (customer_id);
CREATE INDEX ix_queue_currency ON branch.queue (currency);
