CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    note VARCHAR(40),
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    expiry_date DATE,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    priority INTEGER,
    score INTEGER
);

CREATE INDEX ix_queue_note ON branch.queue (note);
CREATE INDEX ix_queue_customer_id ON branch.queue (customer_id);
