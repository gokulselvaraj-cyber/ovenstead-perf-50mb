CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    attempts INTEGER,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    effective_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    note VARCHAR(40),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    term INTEGER
);

CREATE INDEX ix_authorisation_due_date ON cards.authorisation (due_date);
CREATE INDEX ix_authorisation_reason_code ON cards.authorisation (reason_code);
