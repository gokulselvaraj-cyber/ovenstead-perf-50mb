CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.savings_goal (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    effective_date DATE,
    note VARCHAR(40),
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    score INTEGER,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    term INTEGER,
    account_id VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    status VARCHAR(12),
    risk_band VARCHAR(12),
    attempts INTEGER,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    active BOOLEAN,
    region VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_savings_goal_effective_date ON savings.savings_goal (effective_date);
CREATE INDEX ix_savings_goal_note ON savings.savings_goal (note);
