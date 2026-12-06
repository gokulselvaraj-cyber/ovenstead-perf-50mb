CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    effective_date DATE,
    score INTEGER,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    due_date DATE,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_queue_customer_id ON branch.queue (customer_id);
CREATE INDEX ix_queue_product_code ON branch.queue (product_code);
