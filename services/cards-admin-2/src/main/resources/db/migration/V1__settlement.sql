CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.settlement (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    attempts INTEGER,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    priority INTEGER,
    region VARCHAR(12),
    active BOOLEAN,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    effective_date DATE,
    due_date DATE,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_settlement_approved_by ON cards.settlement (approved_by);
CREATE INDEX ix_settlement_reason_code ON cards.settlement (reason_code);
