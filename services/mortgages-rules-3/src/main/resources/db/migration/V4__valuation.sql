CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    score INTEGER,
    currency VARCHAR(40),
    priority INTEGER,
    expiry_date DATE,
    due_date DATE,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    term INTEGER,
    reference VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2)
);

CREATE INDEX ix_valuation_currency ON mortgages.valuation (currency);
CREATE INDEX ix_valuation_expiry_date ON mortgages.valuation (expiry_date);
