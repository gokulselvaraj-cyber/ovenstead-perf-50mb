CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.invitation (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    status VARCHAR(12),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    branch_code VARCHAR(40),
    score INTEGER,
    note VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    attempts INTEGER,
    expiry_date DATE,
    active BOOLEAN,
    region VARCHAR(12),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    account_id VARCHAR(40)
);

CREATE INDEX ix_invitation_approved_by ON onboarding.invitation (approved_by);
CREATE INDEX ix_invitation_external_id ON onboarding.invitation (external_id);
