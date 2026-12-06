"""CardLimit in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CardLimit:
    id: str
    reason_code: str | None = None
    priority: int | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    currency: str | None = None
    effective_date: date | None = None
    channel: str | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    note: str | None = None
    attempts: int | None = None
    active: bool | None = None
    risk_band: str | None = None
    external_id: str | None = None
    region: str | None = None
    status: str | None = None
    score: int | None = None
    reference: str | None = None
    term: int | None = None
    account_id: str | None = None
    rate_percent: Decimal | None = None
    updated_at: datetime | None = None
    due_date: date | None = None
    approved_by: str | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
