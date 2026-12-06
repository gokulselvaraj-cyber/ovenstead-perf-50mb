CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.contact_attempt (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    region VARCHAR(12),
    expiry_date DATE,
    effective_date DATE,
    term INTEGER,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12),
    reference VARCHAR(40),
    priority INTEGER,
    score INTEGER,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    active BOOLEAN
);

CREATE INDEX ix_contact_attempt_due_date ON collections.contact_attempt (due_date);
CREATE INDEX ix_contact_attempt_expiry_date ON collections.contact_attempt (expiry_date);
