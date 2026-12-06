CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    attempts INTEGER,
    score INTEGER,
    currency VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_authorisation_customer_id ON cards.authorisation (customer_id);
CREATE INDEX ix_authorisation_account_id ON cards.authorisation (account_id);
