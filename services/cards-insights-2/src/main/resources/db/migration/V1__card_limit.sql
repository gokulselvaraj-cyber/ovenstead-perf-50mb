CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.card_limit (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    active BOOLEAN,
    term INTEGER,
    account_id VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    effective_date DATE,
    currency VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_card_limit_approved_by ON cards.card_limit (approved_by);
CREATE INDEX ix_card_limit_product_code ON cards.card_limit (product_code);
