"""Subscription in the reporting domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Subscription:
    id: str
    approved_by: str | None = None
    updated_at: datetime | None = None
    score: int | None = None
    created_at: datetime | None = None
    customer_id: str | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    external_id: str | None = None
    due_date: date | None = None
    account_id: str | None = None
    currency: str | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
    status: str | None = None
    region: str | None = None
    risk_band: str | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    attempts: int | None = None
    channel: str | None = None
    amount: Decimal | None = None
    note: str | None = None
    reason_code: str | None = None
    priority: int | None = None
    term: int | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    reference: str | None = None
