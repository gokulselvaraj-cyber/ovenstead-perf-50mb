CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    priority INTEGER,
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    note VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    account_id VARCHAR(40)
);

CREATE INDEX ix_cash_forecast_reason_code ON treasury.cash_forecast (reason_code);
CREATE INDEX ix_cash_forecast_product_code ON treasury.cash_forecast (product_code);
