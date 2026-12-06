"""Valuation in the mortgages domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Valuation:
    id: str
    currency: str | None = None
    term: int | None = None
    region: str | None = None
    expiry_date: date | None = None
    status: str | None = None
    reason_code: str | None = None
    rate_percent: Decimal | None = None
    external_id: str | None = None
    attempts: int | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    updated_at: datetime | None = None
    risk_band: str | None = None
    limit_amount: Decimal | None = None
    score: int | None = None
    effective_date: date | None = None
    amount: Decimal | None = None
    channel: str | None = None
    due_date: date | None = None
    customer_id: str | None = None
    account_id: str | None = None
    approved_by: str | None = None
    active: bool | None = None
    note: str | None = None
    priority: int | None = None
    branch_code: str | None = None
    reference: str | None = None
    created_at: datetime | None = None
