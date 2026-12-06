CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.contact_attempt (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    reason_code VARCHAR(40),
    due_date DATE,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    term INTEGER,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    channel VARCHAR(12),
    note VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_contact_attempt_reason_code ON collections.contact_attempt (reason_code);
CREATE INDEX ix_contact_attempt_due_date ON collections.contact_attempt (due_date);
