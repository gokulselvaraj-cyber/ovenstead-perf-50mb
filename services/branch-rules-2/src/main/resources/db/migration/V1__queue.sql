CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    attempts INTEGER,
    note VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    external_id VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    active BOOLEAN,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_queue_reason_code ON branch.queue (reason_code);
CREATE INDEX ix_queue_expiry_date ON branch.queue (expiry_date);
