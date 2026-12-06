"""Beneficiary in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Beneficiary:
    id: str
    channel: str | None = None
    external_id: str | None = None
    reference: str | None = None
    rate_percent: Decimal | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    approved_by: str | None = None
    active: bool | None = None
    reason_code: str | None = None
    expiry_date: date | None = None
    customer_id: str | None = None
    currency: str | None = None
    attempts: int | None = None
    account_id: str | None = None
    region: str | None = None
    created_at: datetime | None = None
    status: str | None = None
    priority: int | None = None
    term: int | None = None
    updated_at: datetime | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    risk_band: str | None = None
    note: str | None = None
    effective_date: date | None = None
    score: int | None = None
    limit_amount: Decimal | None = None
    due_date: date | None = None
