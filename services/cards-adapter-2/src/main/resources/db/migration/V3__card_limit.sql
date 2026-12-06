CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    expiry_date DATE,
    branch_code VARCHAR(40),
    term INTEGER,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    amount NUMERIC(14,2),
    due_date DATE,
    priority INTEGER
);

CREATE INDEX ix_card_limit_reference ON cards.card_limit (reference);
CREATE INDEX ix_card_limit_product_code ON cards.card_limit (product_code);
