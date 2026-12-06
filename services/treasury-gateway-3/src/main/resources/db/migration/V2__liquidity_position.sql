CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    due_date DATE,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    attempts INTEGER,
    status VARCHAR(12),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    expiry_date DATE,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    priority INTEGER,
    active BOOLEAN,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    term INTEGER,
    reference VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    effective_date DATE,
    branch_code VARCHAR(40)
);

CREATE INDEX ix_liquidity_position_due_date ON treasury.liquidity_position (due_date);
CREATE INDEX ix_liquidity_position_reason_code ON treasury.liquidity_position (reason_code);
