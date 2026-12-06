"""Arrear in the collections domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Arrear:
    id: str
    approved_by: str | None = None
    amount: Decimal | None = None
    active: bool | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    currency: str | None = None
    reason_code: str | None = None
    updated_at: datetime | None = None
    attempts: int | None = None
    external_id: str | None = None
    priority: int | None = None
    term: int | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    effective_date: date | None = None
    channel: str | None = None
    note: str | None = None
    risk_band: str | None = None
    due_date: date | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    status: str | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    reference: str | None = None
    expiry_date: date | None = None
    branch_code: str | None = None
