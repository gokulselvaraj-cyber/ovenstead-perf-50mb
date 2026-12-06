CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    score INTEGER,
    term INTEGER,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    due_date DATE,
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    note VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    effective_date DATE
);

CREATE INDEX ix_valuation_external_id ON mortgages.valuation (external_id);
CREATE INDEX ix_valuation_approved_by ON mortgages.valuation (approved_by);
