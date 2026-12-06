CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    active BOOLEAN,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    priority INTEGER,
    account_id VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    score INTEGER,
    term INTEGER,
    amount NUMERIC(14,2),
    effective_date DATE,
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    status VARCHAR(12)
);

CREATE INDEX ix_cash_forecast_branch_code ON treasury.cash_forecast (branch_code);
CREATE INDEX ix_cash_forecast_account_id ON treasury.cash_forecast (account_id);
