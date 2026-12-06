CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    effective_date DATE,
    priority INTEGER,
    expiry_date DATE,
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    score INTEGER,
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    reference VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    status VARCHAR(12)
);

CREATE INDEX ix_card_account_effective_date ON cards.card_account (effective_date);
CREATE INDEX ix_card_account_expiry_date ON cards.card_account (expiry_date);
