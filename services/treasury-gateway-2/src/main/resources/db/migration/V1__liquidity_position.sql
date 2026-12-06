CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    effective_date DATE,
    priority INTEGER,
    reference VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    score INTEGER,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    status VARCHAR(12),
    term INTEGER,
    due_date DATE,
    attempts INTEGER,
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12)
);

CREATE INDEX ix_liquidity_position_approved_by ON treasury.liquidity_position (approved_by);
CREATE INDEX ix_liquidity_position_note ON treasury.liquidity_position (note);
