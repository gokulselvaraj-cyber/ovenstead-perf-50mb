CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    status VARCHAR(12),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    expiry_date DATE,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    product_code VARCHAR(40),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    channel VARCHAR(12),
    term INTEGER,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    due_date DATE,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40)
);

CREATE INDEX ix_mortgage_case_effective_date ON mortgages.mortgage_case (effective_date);
CREATE INDEX ix_mortgage_case_note ON mortgages.mortgage_case (note);
