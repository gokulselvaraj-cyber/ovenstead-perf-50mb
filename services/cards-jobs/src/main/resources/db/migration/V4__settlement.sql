CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    term INTEGER,
    account_id VARCHAR(40),
    score INTEGER,
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    reference VARCHAR(40),
    effective_date DATE,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    status VARCHAR(12)
);

CREATE INDEX ix_settlement_currency ON cards.settlement (currency);
CREATE INDEX ix_settlement_expiry_date ON cards.settlement (expiry_date);
