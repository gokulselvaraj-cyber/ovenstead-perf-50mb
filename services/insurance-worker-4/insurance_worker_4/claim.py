"""Claim in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Claim:
    id: str
    attempts: int | None = None
    branch_code: str | None = None
    external_id: str | None = None
    risk_band: str | None = None
    term: int | None = None
    effective_date: date | None = None
    channel: str | None = None
    rate_percent: Decimal | None = None
    product_code: str | None = None
    created_at: datetime | None = None
    reference: str | None = None
    priority: int | None = None
    region: str | None = None
    updated_at: datetime | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    fee_amount: Decimal | None = None
    customer_id: str | None = None
    reason_code: str | None = None
    active: bool | None = None
    status: str | None = None
    limit_amount: Decimal | None = None
    approved_by: str | None = None
    account_id: str | None = None
    due_date: date | None = None
    currency: str | None = None
    note: str | None = None
    score: int | None = None
