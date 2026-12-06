CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.promise_to_pay (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    priority INTEGER,
    reference VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    status VARCHAR(12),
    account_id VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_promise_to_pay_reference ON collections.promise_to_pay (reference);
CREATE INDEX ix_promise_to_pay_due_date ON collections.promise_to_pay (due_date);
