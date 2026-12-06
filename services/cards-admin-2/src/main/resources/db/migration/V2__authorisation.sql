CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    effective_date DATE,
    approved_by VARCHAR(40),
    score INTEGER,
    reference VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    attempts INTEGER,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    active BOOLEAN,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    priority INTEGER
);

CREATE INDEX ix_authorisation_currency ON cards.authorisation (currency);
CREATE INDEX ix_authorisation_reason_code ON cards.authorisation (reason_code);
