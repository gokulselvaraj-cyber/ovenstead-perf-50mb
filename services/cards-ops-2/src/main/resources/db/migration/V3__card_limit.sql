CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    term INTEGER,
    expiry_date DATE,
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    channel VARCHAR(12),
    currency VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    account_id VARCHAR(40)
);

CREATE INDEX ix_card_limit_external_id ON cards.card_limit (external_id);
CREATE INDEX ix_card_limit_expiry_date ON cards.card_limit (expiry_date);
