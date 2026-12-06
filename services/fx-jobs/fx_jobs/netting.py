"""Netting in the fx domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Netting:
    id: str
    risk_band: str | None = None
    expiry_date: date | None = None
    account_id: str | None = None
    customer_id: str | None = None
    reason_code: str | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
    attempts: int | None = None
    status: str | None = None
    reference: str | None = None
    effective_date: date | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    score: int | None = None
    term: int | None = None
    due_date: date | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    amount: Decimal | None = None
    channel: str | None = None
    created_at: datetime | None = None
    priority: int | None = None
    external_id: str | None = None
    note: str | None = None
    region: str | None = None
    active: bool | None = None
    branch_code: str | None = None
