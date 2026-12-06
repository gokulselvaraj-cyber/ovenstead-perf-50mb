CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    effective_date DATE,
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    due_date DATE,
    account_id VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    currency VARCHAR(40),
    priority INTEGER,
    term INTEGER,
    region VARCHAR(12),
    external_id VARCHAR(40),
    active BOOLEAN,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40)
);

CREATE INDEX ix_applicant_reference ON onboarding.applicant (reference);
CREATE INDEX ix_applicant_effective_date ON onboarding.applicant (effective_date);
