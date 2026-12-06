CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.control_total (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    due_date DATE,
    external_id VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    term INTEGER,
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    priority INTEGER,
    note VARCHAR(40),
    active BOOLEAN,
    product_code VARCHAR(40)
);

CREATE INDEX ix_control_total_reference ON reconciliation.control_total (reference);
CREATE INDEX ix_control_total_customer_id ON reconciliation.control_total (customer_id);
