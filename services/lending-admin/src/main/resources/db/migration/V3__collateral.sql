CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.collateral (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    due_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    branch_code VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    region VARCHAR(12),
    score INTEGER,
    expiry_date DATE,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_collateral_customer_id ON lending.collateral (customer_id);
CREATE INDEX ix_collateral_reference ON lending.collateral (reference);
