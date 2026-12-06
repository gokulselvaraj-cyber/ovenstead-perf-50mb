CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    due_date DATE,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    priority INTEGER,
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    term INTEGER,
    score INTEGER,
    reference VARCHAR(40),
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    status VARCHAR(12)
);

CREATE INDEX ix_settlement_due_date ON cards.settlement (due_date);
CREATE INDEX ix_settlement_note ON cards.settlement (note);
