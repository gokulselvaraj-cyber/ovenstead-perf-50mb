CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.promise_to_pay (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    score INTEGER,
    channel VARCHAR(12),
    term INTEGER,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    note VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    effective_date DATE,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_promise_to_pay_approved_by ON collections.promise_to_pay (approved_by);
CREATE INDEX ix_promise_to_pay_note ON collections.promise_to_pay (note);
