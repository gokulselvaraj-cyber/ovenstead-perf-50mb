CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    attempts INTEGER,
    external_id VARCHAR(40),
    expiry_date DATE,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    effective_date DATE,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    reference VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_applicant_note ON onboarding.applicant (note);
CREATE INDEX ix_applicant_external_id ON onboarding.applicant (external_id);
