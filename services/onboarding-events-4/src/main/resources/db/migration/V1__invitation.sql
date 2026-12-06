CREATE SCHEMA IF NOT EXISTS onboarding;

CREATE TABLE onboarding.invitation (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    due_date DATE,
    account_id VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    score INTEGER,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_invitation_product_code ON onboarding.invitation (product_code);
CREATE INDEX ix_invitation_customer_id ON onboarding.invitation (customer_id);
