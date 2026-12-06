CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    reason_code VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    effective_date DATE,
    currency VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_liquidity_position_note ON treasury.liquidity_position (note);
CREATE INDEX ix_liquidity_position_expiry_date ON treasury.liquidity_position (expiry_date);
