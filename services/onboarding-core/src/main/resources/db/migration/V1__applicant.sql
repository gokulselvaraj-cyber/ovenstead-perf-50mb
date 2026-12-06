CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    currency VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    product_code VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    channel VARCHAR(12),
    priority INTEGER,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    active BOOLEAN,
    approved_by VARCHAR(40),
    expiry_date DATE
);

CREATE INDEX ix_applicant_reason_code ON onboarding.applicant (reason_code);
CREATE INDEX ix_applicant_currency ON onboarding.applicant (currency);
