CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.collateral (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    due_date DATE,
    priority INTEGER
);

CREATE INDEX ix_collateral_product_code ON lending.collateral (product_code);
CREATE INDEX ix_collateral_approved_by ON lending.collateral (approved_by);
