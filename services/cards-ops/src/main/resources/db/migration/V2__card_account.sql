CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_account (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    note VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    term INTEGER,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    due_date DATE
);

CREATE INDEX ix_card_account_customer_id ON cards.card_account (customer_id);
CREATE INDEX ix_card_account_effective_date ON cards.card_account (effective_date);
