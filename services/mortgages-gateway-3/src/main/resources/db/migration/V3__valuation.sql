CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    expiry_date DATE,
    note VARCHAR(40),
    status VARCHAR(12),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    score INTEGER,
    due_date DATE,
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    external_id VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    region VARCHAR(12),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_valuation_reason_code ON mortgages.valuation (reason_code);
CREATE INDEX ix_valuation_expiry_date ON mortgages.valuation (expiry_date);
