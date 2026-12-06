CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    attempts INTEGER,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    channel VARCHAR(12),
    priority INTEGER,
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    branch_code VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    reference VARCHAR(40),
    active BOOLEAN,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40)
);

CREATE INDEX ix_valuation_account_id ON mortgages.valuation (account_id);
CREATE INDEX ix_valuation_customer_id ON mortgages.valuation (customer_id);
