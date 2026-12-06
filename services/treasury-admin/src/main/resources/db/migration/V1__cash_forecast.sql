CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    term INTEGER,
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    account_id VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    amount NUMERIC(14,2),
    region VARCHAR(12),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    score INTEGER,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_cash_forecast_expiry_date ON treasury.cash_forecast (expiry_date);
CREATE INDEX ix_cash_forecast_account_id ON treasury.cash_forecast (account_id);
