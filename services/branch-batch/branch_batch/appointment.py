"""Appointment in the branch domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Appointment:
    id: str
    note: str | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    region: str | None = None
    account_id: str | None = None
    fee_amount: Decimal | None = None
    reference: str | None = None
    reason_code: str | None = None
    score: int | None = None
    channel: str | None = None
    limit_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    customer_id: str | None = None
    product_code: str | None = None
    active: bool | None = None
    amount: Decimal | None = None
    status: str | None = None
    priority: int | None = None
    risk_band: str | None = None
    external_id: str | None = None
    created_at: datetime | None = None
    effective_date: date | None = None
    due_date: date | None = None
    term: int | None = None
    attempts: int | None = None
