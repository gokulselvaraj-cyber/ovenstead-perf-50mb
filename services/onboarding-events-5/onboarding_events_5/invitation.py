"""Invitation in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Invitation:
    id: str
    term: int | None = None
    branch_code: str | None = None
    updated_at: datetime | None = None
    active: bool | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    priority: int | None = None
    status: str | None = None
    expiry_date: date | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    external_id: str | None = None
    reference: str | None = None
    region: str | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    currency: str | None = None
    created_at: datetime | None = None
    attempts: int | None = None
    account_id: str | None = None
    amount: Decimal | None = None
    effective_date: date | None = None
    score: int | None = None
    limit_amount: Decimal | None = None
    channel: str | None = None
    approved_by: str | None = None
    note: str | None = None
