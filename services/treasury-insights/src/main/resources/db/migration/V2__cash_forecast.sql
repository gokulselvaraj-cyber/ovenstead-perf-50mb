CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    currency VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    effective_date DATE,
    approved_by VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    branch_code VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    reference VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    attempts INTEGER,
    product_code VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_cash_forecast_reason_code ON treasury.cash_forecast (reason_code);
CREATE INDEX ix_cash_forecast_customer_id ON treasury.cash_forecast (customer_id);
