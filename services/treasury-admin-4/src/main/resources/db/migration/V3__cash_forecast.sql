CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    account_id VARCHAR(40),
    active BOOLEAN,
    priority INTEGER,
    note VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_cash_forecast_approved_by ON treasury.cash_forecast (approved_by);
CREATE INDEX ix_cash_forecast_due_date ON treasury.cash_forecast (due_date);
