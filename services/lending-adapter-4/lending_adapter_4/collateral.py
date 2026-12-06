"""Collateral in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Collateral:
    id: str
    product_code: str | None = None
    amount: Decimal | None = None
    external_id: str | None = None
    approved_by: str | None = None
    risk_band: str | None = None
    account_id: str | None = None
    currency: str | None = None
    rate_percent: Decimal | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
    expiry_date: date | None = None
    note: str | None = None
    attempts: int | None = None
    customer_id: str | None = None
    status: str | None = None
    active: bool | None = None
    created_at: datetime | None = None
    channel: str | None = None
    reference: str | None = None
    branch_code: str | None = None
    due_date: date | None = None
    reason_code: str | None = None
    term: int | None = None
    priority: int | None = None
    updated_at: datetime | None = None
    effective_date: date | None = None
