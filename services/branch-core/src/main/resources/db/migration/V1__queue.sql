CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.queue (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    currency VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    active BOOLEAN,
    note VARCHAR(40),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    attempts INTEGER,
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_queue_branch_code ON branch.queue (branch_code);
CREATE INDEX ix_queue_due_date ON branch.queue (due_date);
