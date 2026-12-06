CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    expiry_date DATE,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    region VARCHAR(12),
    score INTEGER
);

CREATE INDEX ix_applicant_currency ON onboarding.applicant (currency);
CREATE INDEX ix_applicant_product_code ON onboarding.applicant (product_code);
