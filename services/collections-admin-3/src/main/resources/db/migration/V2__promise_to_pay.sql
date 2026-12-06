CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.promise_to_pay (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    score INTEGER,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    attempts INTEGER,
    term INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    channel VARCHAR(12),
    region VARCHAR(12),
    due_date DATE
);

CREATE INDEX ix_promise_to_pay_note ON collections.promise_to_pay (note);
CREATE INDEX ix_promise_to_pay_approved_by ON collections.promise_to_pay (approved_by);
