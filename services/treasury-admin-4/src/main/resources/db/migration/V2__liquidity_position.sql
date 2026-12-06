CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    product_code VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    note VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    reference VARCHAR(40)
);

CREATE INDEX ix_liquidity_position_product_code ON treasury.liquidity_position (product_code);
CREATE INDEX ix_liquidity_position_note ON treasury.liquidity_position (note);
