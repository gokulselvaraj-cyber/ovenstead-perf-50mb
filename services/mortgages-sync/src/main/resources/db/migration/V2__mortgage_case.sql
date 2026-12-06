CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    due_date DATE,
    external_id VARCHAR(40),
    effective_date DATE,
    account_id VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    active BOOLEAN,
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    note VARCHAR(40)
);

CREATE INDEX ix_mortgage_case_currency ON mortgages.mortgage_case (currency);
CREATE INDEX ix_mortgage_case_expiry_date ON mortgages.mortgage_case (expiry_date);
