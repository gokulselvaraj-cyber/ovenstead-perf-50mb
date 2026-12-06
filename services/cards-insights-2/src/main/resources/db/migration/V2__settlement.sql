CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    active BOOLEAN,
    account_id VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    status VARCHAR(12),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    term INTEGER,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    effective_date DATE,
    due_date DATE,
    reference VARCHAR(40)
);

CREATE INDEX ix_settlement_account_id ON cards.settlement (account_id);
CREATE INDEX ix_settlement_expiry_date ON cards.settlement (expiry_date);
