CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    due_date DATE,
    status VARCHAR(12),
    product_code VARCHAR(40),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    priority INTEGER,
    reason_code VARCHAR(40),
    active BOOLEAN
);

CREATE INDEX ix_valuation_currency ON mortgages.valuation (currency);
CREATE INDEX ix_valuation_effective_date ON mortgages.valuation (effective_date);
