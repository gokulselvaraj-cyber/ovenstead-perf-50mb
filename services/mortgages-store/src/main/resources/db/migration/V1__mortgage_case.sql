CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    term INTEGER,
    amount NUMERIC(14,2),
    expiry_date DATE,
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    active BOOLEAN,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    attempts INTEGER,
    product_code VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    account_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    reason_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    due_date DATE
);

CREATE INDEX ix_mortgage_case_customer_id ON mortgages.mortgage_case (customer_id);
CREATE INDEX ix_mortgage_case_expiry_date ON mortgages.mortgage_case (expiry_date);
