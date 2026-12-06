CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    due_date DATE,
    currency VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    note VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    channel VARCHAR(12),
    term INTEGER,
    priority INTEGER,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    score INTEGER
);

CREATE INDEX ix_card_account_reason_code ON cards.card_account (reason_code);
CREATE INDEX ix_card_account_approved_by ON cards.card_account (approved_by);
