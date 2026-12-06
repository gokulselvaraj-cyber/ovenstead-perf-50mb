CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    expiry_date DATE,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    due_date DATE,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    status VARCHAR(12),
    region VARCHAR(12),
    effective_date DATE,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER
);

CREATE INDEX ix_card_account_external_id ON cards.card_account (external_id);
CREATE INDEX ix_card_account_branch_code ON cards.card_account (branch_code);
