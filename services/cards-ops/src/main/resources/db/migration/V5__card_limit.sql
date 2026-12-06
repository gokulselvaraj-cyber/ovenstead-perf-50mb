CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    region VARCHAR(12),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    priority INTEGER,
    note VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    attempts INTEGER,
    score INTEGER,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    due_date DATE,
    status VARCHAR(12)
);

CREATE INDEX ix_card_limit_product_code ON cards.card_limit (product_code);
CREATE INDEX ix_card_limit_currency ON cards.card_limit (currency);
