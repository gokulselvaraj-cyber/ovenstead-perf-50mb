CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.contact_attempt (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    term INTEGER,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    attempts INTEGER,
    region VARCHAR(12),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    priority INTEGER,
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_contact_attempt_approved_by ON collections.contact_attempt (approved_by);
CREATE INDEX ix_contact_attempt_customer_id ON collections.contact_attempt (customer_id);
