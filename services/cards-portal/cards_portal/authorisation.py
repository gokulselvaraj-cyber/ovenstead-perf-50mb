"""Authorisation in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Authorisation:
    id: str
    branch_code: str | None = None
    product_code: str | None = None
    effective_date: date | None = None
    reference: str | None = None
    priority: int | None = None
    approved_by: str | None = None
    attempts: int | None = None
    active: bool | None = None
    amount: Decimal | None = None
    expiry_date: date | None = None
    rate_percent: Decimal | None = None
    channel: str | None = None
    account_id: str | None = None
    external_id: str | None = None
    term: int | None = None
    limit_amount: Decimal | None = None
    currency: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    customer_id: str | None = None
    status: str | None = None
    region: str | None = None
    reason_code: str | None = None
    created_at: datetime | None = None
    risk_band: str | None = None
    note: str | None = None
    score: int | None = None
    updated_at: datetime | None = None
