CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    external_id VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    channel VARCHAR(12),
    priority INTEGER,
    product_code VARCHAR(40),
    score INTEGER
);

CREATE INDEX ix_valuation_external_id ON mortgages.valuation (external_id);
CREATE INDEX ix_valuation_due_date ON mortgages.valuation (due_date);
