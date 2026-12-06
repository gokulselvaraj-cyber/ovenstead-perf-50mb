"""Arrangement in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Arrangement:
    id: str
    score: int | None = None
    reference: str | None = None
    priority: int | None = None
    risk_band: str | None = None
    fee_amount: Decimal | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    limit_amount: Decimal | None = None
    customer_id: str | None = None
    due_date: date | None = None
    expiry_date: date | None = None
    account_id: str | None = None
    channel: str | None = None
    active: bool | None = None
    updated_at: datetime | None = None
    branch_code: str | None = None
    attempts: int | None = None
    currency: str | None = None
    term: int | None = None
    rate_percent: Decimal | None = None
    created_at: datetime | None = None
    note: str | None = None
    external_id: str | None = None
    region: str | None = None
    effective_date: date | None = None
    product_code: str | None = None
    status: str | None = None
    approved_by: str | None = None
