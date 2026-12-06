CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    status VARCHAR(12),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    currency VARCHAR(40),
    region VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    effective_date DATE,
    account_id VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER
);

CREATE INDEX ix_cash_forecast_note ON treasury.cash_forecast (note);
CREATE INDEX ix_cash_forecast_external_id ON treasury.cash_forecast (external_id);
