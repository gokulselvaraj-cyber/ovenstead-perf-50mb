CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    product_code VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reason_code VARCHAR(40),
    attempts INTEGER,
    due_date DATE,
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    reference VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    score INTEGER,
    currency VARCHAR(40)
);

CREATE INDEX ix_liquidity_position_expiry_date ON treasury.liquidity_position (expiry_date);
CREATE INDEX ix_liquidity_position_approved_by ON treasury.liquidity_position (approved_by);
