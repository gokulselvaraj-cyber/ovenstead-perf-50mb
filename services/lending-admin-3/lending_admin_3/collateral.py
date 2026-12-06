"""Collateral in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Collateral:
    id: str
    risk_band: str | None = None
    rate_percent: Decimal | None = None
    approved_by: str | None = None
    expiry_date: date | None = None
    branch_code: str | None = None
    note: str | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    status: str | None = None
    effective_date: date | None = None
    score: int | None = None
    account_id: str | None = None
    term: int | None = None
    reason_code: str | None = None
    currency: str | None = None
    due_date: date | None = None
    attempts: int | None = None
    region: str | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
    reference: str | None = None
    active: bool | None = None
    external_id: str | None = None
    updated_at: datetime | None = None
    priority: int | None = None
    customer_id: str | None = None
    channel: str | None = None
    product_code: str | None = None
