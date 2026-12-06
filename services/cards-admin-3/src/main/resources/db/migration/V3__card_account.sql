CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    region VARCHAR(12),
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    score INTEGER,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    expiry_date DATE,
    due_date DATE,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    term INTEGER,
    external_id VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    product_code VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    account_id VARCHAR(40)
);

CREATE INDEX ix_card_account_currency ON cards.card_account (currency);
CREATE INDEX ix_card_account_approved_by ON cards.card_account (approved_by);
