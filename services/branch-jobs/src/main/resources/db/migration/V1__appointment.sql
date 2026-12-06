CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    priority INTEGER,
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    currency VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    effective_date DATE,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_appointment_approved_by ON branch.appointment (approved_by);
CREATE INDEX ix_appointment_note ON branch.appointment (note);
