CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    region VARCHAR(12),
    note VARCHAR(40),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    expiry_date DATE,
    term INTEGER,
    channel VARCHAR(12),
    reference VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_mortgage_case_external_id ON mortgages.mortgage_case (external_id);
CREATE INDEX ix_mortgage_case_due_date ON mortgages.mortgage_case (due_date);
