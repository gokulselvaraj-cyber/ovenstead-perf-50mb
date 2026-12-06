"""Token in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Token:
    id: str
    priority: int | None = None
    due_date: date | None = None
    risk_band: str | None = None
    branch_code: str | None = None
    approved_by: str | None = None
    status: str | None = None
    rate_percent: Decimal | None = None
    fee_amount: Decimal | None = None
    note: str | None = None
    currency: str | None = None
    external_id: str | None = None
    attempts: int | None = None
    limit_amount: Decimal | None = None
    effective_date: date | None = None
    channel: str | None = None
    account_id: str | None = None
    region: str | None = None
    reason_code: str | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    customer_id: str | None = None
    created_at: datetime | None = None
    term: int | None = None
    reference: str | None = None
    updated_at: datetime | None = None
    score: int | None = None
    active: bool | None = None
    amount: Decimal | None = None
