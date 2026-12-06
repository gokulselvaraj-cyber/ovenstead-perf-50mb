CREATE SCHEMA IF NOT EXISTS treasury;

CREATE TABLE treasury.cash_forecast (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    currency VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    due_date DATE,
    account_id VARCHAR(40),
    term INTEGER,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_cash_forecast_branch_code ON treasury.cash_forecast (branch_code);
CREATE INDEX ix_cash_forecast_customer_id ON treasury.cash_forecast (customer_id);
