CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    priority INTEGER,
    due_date DATE,
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    term INTEGER,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE,
    product_code VARCHAR(40),
    score INTEGER,
    account_id VARCHAR(40),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_mortgage_case_due_date ON mortgages.mortgage_case (due_date);
CREATE INDEX ix_mortgage_case_effective_date ON mortgages.mortgage_case (effective_date);
