CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.invitation (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    note VARCHAR(40),
    score INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    due_date DATE,
    active BOOLEAN,
    product_code VARCHAR(40),
    region VARCHAR(12),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    expiry_date DATE,
    status VARCHAR(12),
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_invitation_external_id ON onboarding.invitation (external_id);
CREATE INDEX ix_invitation_note ON onboarding.invitation (note);
