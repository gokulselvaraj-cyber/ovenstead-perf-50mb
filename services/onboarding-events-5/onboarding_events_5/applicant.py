"""Applicant in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Applicant:
    id: str
    product_code: str | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    reason_code: str | None = None
    active: bool | None = None
    note: str | None = None
    score: int | None = None
    attempts: int | None = None
    status: str | None = None
    due_date: date | None = None
    currency: str | None = None
    approved_by: str | None = None
    external_id: str | None = None
    rate_percent: Decimal | None = None
    channel: str | None = None
    priority: int | None = None
    risk_band: str | None = None
    term: int | None = None
    reference: str | None = None
    effective_date: date | None = None
    account_id: str | None = None
    branch_code: str | None = None
    updated_at: datetime | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    created_at: datetime | None = None
    region: str | None = None
    fee_amount: Decimal | None = None
