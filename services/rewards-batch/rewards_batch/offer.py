"""Offer in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Offer:
    id: str
    status: str | None = None
    approved_by: str | None = None
    rate_percent: Decimal | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    channel: str | None = None
    priority: int | None = None
    region: str | None = None
    reference: str | None = None
    product_code: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    score: int | None = None
    attempts: int | None = None
    customer_id: str | None = None
    effective_date: date | None = None
    term: int | None = None
    due_date: date | None = None
    created_at: datetime | None = None
    currency: str | None = None
    branch_code: str | None = None
    fee_amount: Decimal | None = None
    reason_code: str | None = None
    note: str | None = None
    expiry_date: date | None = None
    updated_at: datetime | None = None
    external_id: str | None = None
    active: bool | None = None
