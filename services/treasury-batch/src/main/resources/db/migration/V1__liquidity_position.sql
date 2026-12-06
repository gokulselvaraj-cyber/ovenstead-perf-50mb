CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    priority INTEGER,
    active BOOLEAN,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    score INTEGER,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    due_date DATE,
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    expiry_date DATE,
    term INTEGER
);

CREATE INDEX ix_liquidity_position_reason_code ON treasury.liquidity_position (reason_code);
CREATE INDEX ix_liquidity_position_customer_id ON treasury.liquidity_position (customer_id);
