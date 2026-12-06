CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    note VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    account_id VARCHAR(40),
    region VARCHAR(12),
    currency VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    effective_date DATE,
    active BOOLEAN
);

CREATE INDEX ix_authorisation_external_id ON cards.authorisation (external_id);
CREATE INDEX ix_authorisation_due_date ON cards.authorisation (due_date);
