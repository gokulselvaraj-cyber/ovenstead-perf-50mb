CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.collateral (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    currency VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    product_code VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40)
);

CREATE INDEX ix_collateral_account_id ON lending.collateral (account_id);
CREATE INDEX ix_collateral_reason_code ON lending.collateral (reason_code);
