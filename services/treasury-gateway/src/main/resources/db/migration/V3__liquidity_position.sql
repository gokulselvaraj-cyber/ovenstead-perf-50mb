CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    score INTEGER,
    branch_code VARCHAR(40),
    due_date DATE,
    expiry_date DATE,
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    priority INTEGER,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    status VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    note VARCHAR(40),
    external_id VARCHAR(40),
    attempts INTEGER
);

CREATE INDEX ix_liquidity_position_product_code ON treasury.liquidity_position (product_code);
CREATE INDEX ix_liquidity_position_branch_code ON treasury.liquidity_position (branch_code);
