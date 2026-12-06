CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.applicant (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    priority INTEGER,
    note VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    status VARCHAR(12),
    attempts INTEGER,
    approved_by VARCHAR(40),
    due_date DATE,
    term INTEGER,
    product_code VARCHAR(40),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    active BOOLEAN,
    score INTEGER,
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    external_id VARCHAR(40)
);

CREATE INDEX ix_applicant_note ON onboarding.applicant (note);
CREATE INDEX ix_applicant_customer_id ON onboarding.applicant (customer_id);
