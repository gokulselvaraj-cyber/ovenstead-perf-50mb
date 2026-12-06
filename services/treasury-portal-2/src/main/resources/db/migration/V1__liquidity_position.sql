CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    effective_date DATE,
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    term INTEGER,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    active BOOLEAN
);

CREATE INDEX ix_liquidity_position_reference ON treasury.liquidity_position (reference);
CREATE INDEX ix_liquidity_position_customer_id ON treasury.liquidity_position (customer_id);
