CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.authorisation (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    effective_date DATE,
    approved_by VARCHAR(40),
    term INTEGER,
    active BOOLEAN,
    account_id VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    product_code VARCHAR(40),
    due_date DATE,
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_authorisation_effective_date ON cards.authorisation (effective_date);
CREATE INDEX ix_authorisation_approved_by ON cards.authorisation (approved_by);
