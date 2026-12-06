CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    active BOOLEAN,
    approved_by VARCHAR(40),
    priority INTEGER,
    score INTEGER,
    status VARCHAR(12),
    term INTEGER,
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    effective_date DATE,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_cash_forecast_note ON treasury.cash_forecast (note);
CREATE INDEX ix_cash_forecast_currency ON treasury.cash_forecast (currency);
