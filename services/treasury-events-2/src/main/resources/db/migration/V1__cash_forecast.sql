CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    external_id VARCHAR(40),
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    attempts INTEGER,
    note VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    expiry_date DATE,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    amount NUMERIC(14,2),
    status VARCHAR(12)
);

CREATE INDEX ix_cash_forecast_effective_date ON treasury.cash_forecast (effective_date);
CREATE INDEX ix_cash_forecast_reference ON treasury.cash_forecast (reference);
