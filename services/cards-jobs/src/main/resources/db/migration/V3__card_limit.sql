CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    expiry_date DATE,
    attempts INTEGER,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    effective_date DATE,
    due_date DATE,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_card_limit_external_id ON cards.card_limit (external_id);
CREATE INDEX ix_card_limit_approved_by ON cards.card_limit (approved_by);
