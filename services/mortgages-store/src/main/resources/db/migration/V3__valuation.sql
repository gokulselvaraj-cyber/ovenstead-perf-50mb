CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    attempts INTEGER,
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    expiry_date DATE,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    approved_by VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    term INTEGER,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    note VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_valuation_effective_date ON mortgages.valuation (effective_date);
CREATE INDEX ix_valuation_expiry_date ON mortgages.valuation (expiry_date);
