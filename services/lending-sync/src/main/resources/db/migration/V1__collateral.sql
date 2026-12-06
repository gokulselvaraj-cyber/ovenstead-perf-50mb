CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.collateral (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    note VARCHAR(40),
    status VARCHAR(12),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    expiry_date DATE,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    term INTEGER,
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40)
);

CREATE INDEX ix_collateral_branch_code ON lending.collateral (branch_code);
CREATE INDEX ix_collateral_effective_date ON lending.collateral (effective_date);
