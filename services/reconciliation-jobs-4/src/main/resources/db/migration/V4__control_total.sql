CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.control_total (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    priority INTEGER,
    reference VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    active BOOLEAN,
    expiry_date DATE,
    term INTEGER,
    external_id VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40)
);

CREATE INDEX ix_control_total_approved_by ON reconciliation.control_total (approved_by);
CREATE INDEX ix_control_total_reason_code ON reconciliation.control_total (reason_code);
