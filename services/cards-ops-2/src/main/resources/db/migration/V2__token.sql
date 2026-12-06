CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.token (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    attempts INTEGER,
    due_date DATE,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    score INTEGER,
    note VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_token_approved_by ON cards.token (approved_by);
CREATE INDEX ix_token_branch_code ON cards.token (branch_code);
