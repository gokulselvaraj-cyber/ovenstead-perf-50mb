"""Authorisation in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Authorisation:
    id: str
    expiry_date: date | None = None
    branch_code: str | None = None
    channel: str | None = None
    updated_at: datetime | None = None
    rate_percent: Decimal | None = None
    reference: str | None = None
    account_id: str | None = None
    region: str | None = None
    active: bool | None = None
    status: str | None = None
    limit_amount: Decimal | None = None
    attempts: int | None = None
    risk_band: str | None = None
    fee_amount: Decimal | None = None
    currency: str | None = None
    effective_date: date | None = None
    priority: int | None = None
    reason_code: str | None = None
    score: int | None = None
    external_id: str | None = None
    product_code: str | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    term: int | None = None
    due_date: date | None = None
    note: str | None = None
    customer_id: str | None = None
    created_at: datetime | None = None
