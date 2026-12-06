CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    product_code VARCHAR(40),
    due_date DATE,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    attempts INTEGER,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    expiry_date DATE,
    priority INTEGER,
    reference VARCHAR(40),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    effective_date DATE
);

CREATE INDEX ix_mortgage_case_product_code ON mortgages.mortgage_case (product_code);
CREATE INDEX ix_mortgage_case_due_date ON mortgages.mortgage_case (due_date);
