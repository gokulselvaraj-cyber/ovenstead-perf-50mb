"""Token in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Token:
    id: str
    created_at: datetime | None = None
    reason_code: str | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    currency: str | None = None
    active: bool | None = None
    region: str | None = None
    score: int | None = None
    rate_percent: Decimal | None = None
    reference: str | None = None
    expiry_date: date | None = None
    term: int | None = None
    risk_band: str | None = None
    external_id: str | None = None
    note: str | None = None
    product_code: str | None = None
    status: str | None = None
    amount: Decimal | None = None
    effective_date: date | None = None
    account_id: str | None = None
    attempts: int | None = None
    limit_amount: Decimal | None = None
    fee_amount: Decimal | None = None
    priority: int | None = None
    approved_by: str | None = None
    due_date: date | None = None
    channel: str | None = None
    updated_at: datetime | None = None
