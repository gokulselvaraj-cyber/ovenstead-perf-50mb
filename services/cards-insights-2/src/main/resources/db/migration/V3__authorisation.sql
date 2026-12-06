CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    term INTEGER,
    note VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    customer_id VARCHAR(40)
);

CREATE INDEX ix_authorisation_reason_code ON cards.authorisation (reason_code);
CREATE INDEX ix_authorisation_reference ON cards.authorisation (reference);
