CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.mortgage_case (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    expiry_date DATE,
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    term INTEGER,
    created_at TIMESTAMPTZ,
    score INTEGER,
    approved_by VARCHAR(40),
    due_date DATE,
    product_code VARCHAR(40),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    currency VARCHAR(40)
);

CREATE INDEX ix_mortgage_case_reason_code ON mortgages.mortgage_case (reason_code);
CREATE INDEX ix_mortgage_case_account_id ON mortgages.mortgage_case (account_id);
