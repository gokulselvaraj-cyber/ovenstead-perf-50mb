CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    status VARCHAR(12),
    score INTEGER,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    expiry_date DATE,
    effective_date DATE,
    note VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_card_account_external_id ON cards.card_account (external_id);
CREATE INDEX ix_card_account_reason_code ON cards.card_account (reason_code);
