CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    effective_date DATE,
    active BOOLEAN,
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    score INTEGER,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    product_code VARCHAR(40)
);

CREATE INDEX ix_cash_forecast_effective_date ON treasury.cash_forecast (effective_date);
CREATE INDEX ix_cash_forecast_expiry_date ON treasury.cash_forecast (expiry_date);
