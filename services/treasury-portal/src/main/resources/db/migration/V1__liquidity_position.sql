CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.liquidity_position (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    term INTEGER,
    due_date DATE,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    account_id VARCHAR(40),
    attempts INTEGER,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    reference VARCHAR(40)
);

CREATE INDEX ix_liquidity_position_approved_by ON treasury.liquidity_position (approved_by);
CREATE INDEX ix_liquidity_position_external_id ON treasury.liquidity_position (external_id);
