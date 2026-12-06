CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    reason_code VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    due_date DATE,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    priority INTEGER,
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_settlement_reason_code ON cards.settlement (reason_code);
CREATE INDEX ix_settlement_due_date ON cards.settlement (due_date);
