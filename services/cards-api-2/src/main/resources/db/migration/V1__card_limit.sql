CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    branch_code VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    note VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    priority INTEGER,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    score INTEGER,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_card_limit_customer_id ON cards.card_limit (customer_id);
CREATE INDEX ix_card_limit_effective_date ON cards.card_limit (effective_date);
