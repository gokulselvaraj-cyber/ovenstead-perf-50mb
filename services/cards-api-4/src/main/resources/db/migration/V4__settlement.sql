CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    status VARCHAR(12),
    term INTEGER,
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    expiry_date DATE,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    external_id VARCHAR(40)
);

CREATE INDEX ix_settlement_reason_code ON cards.settlement (reason_code);
CREATE INDEX ix_settlement_reference ON cards.settlement (reference);
