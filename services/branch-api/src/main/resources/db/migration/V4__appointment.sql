CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    account_id VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    expiry_date DATE,
    product_code VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    external_id VARCHAR(40),
    score INTEGER,
    due_date DATE
);

CREATE INDEX ix_appointment_reason_code ON branch.appointment (reason_code);
CREATE INDEX ix_appointment_approved_by ON branch.appointment (approved_by);
