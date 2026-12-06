CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    status VARCHAR(12),
    effective_date DATE,
    branch_code VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    amount NUMERIC(14,2),
    region VARCHAR(12),
    term INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    reason_code VARCHAR(40),
    priority INTEGER,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    product_code VARCHAR(40)
);

CREATE INDEX ix_mortgage_case_approved_by ON mortgages.mortgage_case (approved_by);
CREATE INDEX ix_mortgage_case_effective_date ON mortgages.mortgage_case (effective_date);
