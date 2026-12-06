CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    term INTEGER,
    channel VARCHAR(12),
    note VARCHAR(40),
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    product_code VARCHAR(40),
    attempts INTEGER,
    priority INTEGER,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_cash_forecast_currency ON treasury.cash_forecast (currency);
CREATE INDEX ix_cash_forecast_effective_date ON treasury.cash_forecast (effective_date);
