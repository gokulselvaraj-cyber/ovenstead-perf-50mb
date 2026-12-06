CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.maturity (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    score INTEGER,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    due_date DATE
);

CREATE INDEX ix_maturity_account_id ON savings.maturity (account_id);
CREATE INDEX ix_maturity_currency ON savings.maturity (currency);
