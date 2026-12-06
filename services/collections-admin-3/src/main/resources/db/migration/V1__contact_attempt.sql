CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.contact_attempt (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    score INTEGER,
    product_code VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    term INTEGER,
    region VARCHAR(12),
    expiry_date DATE,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    priority INTEGER,
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_contact_attempt_due_date ON collections.contact_attempt (due_date);
CREATE INDEX ix_contact_attempt_product_code ON collections.contact_attempt (product_code);
