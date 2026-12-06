CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    effective_date DATE,
    expiry_date DATE,
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    region VARCHAR(12),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    reason_code VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_applicant_due_date ON onboarding.applicant (due_date);
CREATE INDEX ix_applicant_external_id ON onboarding.applicant (external_id);
