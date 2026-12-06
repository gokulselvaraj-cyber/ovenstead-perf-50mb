CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    score INTEGER,
    term INTEGER,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    due_date DATE,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    reason_code VARCHAR(40)
);

CREATE INDEX ix_liquidity_position_expiry_date ON treasury.liquidity_position (expiry_date);
CREATE INDEX ix_liquidity_position_currency ON treasury.liquidity_position (currency);
