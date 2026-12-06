CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    reference VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    active BOOLEAN,
    score INTEGER
);

CREATE INDEX ix_token_note ON cards.token (note);
CREATE INDEX ix_token_approved_by ON cards.token (approved_by);
