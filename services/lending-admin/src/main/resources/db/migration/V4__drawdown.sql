CREATE SCHEMA IF NOT EXISTS lending;

CREATE TABLE lending.drawdown (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    account_id VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    status VARCHAR(12),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    attempts INTEGER,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    term INTEGER,
    expiry_date DATE,
    external_id VARCHAR(40)
);

CREATE INDEX ix_drawdown_account_id ON lending.drawdown (account_id);
CREATE INDEX ix_drawdown_due_date ON lending.drawdown (due_date);
