CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.invitation (
    id VARCHAR(36) PRIMARY KEY,
    amount NUMERIC(14,2),
    priority INTEGER,
    active BOOLEAN,
    reason_code VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    account_id VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    external_id VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_invitation_reason_code ON onboarding.invitation (reason_code);
CREATE INDEX ix_invitation_note ON onboarding.invitation (note);
