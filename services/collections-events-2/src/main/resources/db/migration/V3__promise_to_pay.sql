CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.promise_to_pay (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    expiry_date DATE,
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    term INTEGER,
    effective_date DATE,
    active BOOLEAN
);

CREATE INDEX ix_promise_to_pay_approved_by ON collections.promise_to_pay (approved_by);
CREATE INDEX ix_promise_to_pay_due_date ON collections.promise_to_pay (due_date);
