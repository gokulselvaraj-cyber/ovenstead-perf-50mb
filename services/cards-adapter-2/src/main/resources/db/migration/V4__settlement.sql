CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    due_date DATE,
    attempts INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    amount NUMERIC(14,2),
    score INTEGER,
    effective_date DATE,
    account_id VARCHAR(40),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    customer_id VARCHAR(40),
    priority INTEGER,
    product_code VARCHAR(40),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    expiry_date DATE,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_settlement_reason_code ON cards.settlement (reason_code);
CREATE INDEX ix_settlement_due_date ON cards.settlement (due_date);
