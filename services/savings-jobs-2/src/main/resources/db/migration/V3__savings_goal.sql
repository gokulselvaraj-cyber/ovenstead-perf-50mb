CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.savings_goal (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    priority INTEGER,
    approved_by VARCHAR(40),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    active BOOLEAN,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    term INTEGER,
    product_code VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    status VARCHAR(12),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    account_id VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    rate_percent NUMERIC(6,3),
    effective_date DATE
);

CREATE INDEX ix_savings_goal_approved_by ON savings.savings_goal (approved_by);
CREATE INDEX ix_savings_goal_reference ON savings.savings_goal (reference);
