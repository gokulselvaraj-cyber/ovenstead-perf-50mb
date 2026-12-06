CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    region VARCHAR(12),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER
);

CREATE INDEX ix_card_limit_due_date ON cards.card_limit (due_date);
CREATE INDEX ix_card_limit_account_id ON cards.card_limit (account_id);
