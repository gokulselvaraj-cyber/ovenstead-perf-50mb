CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    effective_date DATE,
    note VARCHAR(40),
    priority INTEGER,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    score INTEGER,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12)
);

CREATE INDEX ix_cash_forecast_external_id ON treasury.cash_forecast (external_id);
CREATE INDEX ix_cash_forecast_customer_id ON treasury.cash_forecast (customer_id);
