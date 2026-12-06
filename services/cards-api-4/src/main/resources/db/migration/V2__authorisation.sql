CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    attempts INTEGER,
    score INTEGER,
    active BOOLEAN,
    channel VARCHAR(12),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    term INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    note VARCHAR(40),
    product_code VARCHAR(40),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_authorisation_effective_date ON cards.authorisation (effective_date);
CREATE INDEX ix_authorisation_currency ON cards.authorisation (currency);
