CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    status VARCHAR(12),
    effective_date DATE,
    external_id VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    score INTEGER,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_valuation_effective_date ON mortgages.valuation (effective_date);
CREATE INDEX ix_valuation_external_id ON mortgages.valuation (external_id);
