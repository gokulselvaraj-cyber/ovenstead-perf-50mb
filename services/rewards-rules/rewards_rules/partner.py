"""Partner in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Partner:
    id: str
    approved_by: str | None = None
    fee_amount: Decimal | None = None
    reference: str | None = None
    created_at: datetime | None = None
    external_id: str | None = None
    priority: int | None = None
    currency: str | None = None
    region: str | None = None
    updated_at: datetime | None = None
    limit_amount: Decimal | None = None
    branch_code: str | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    active: bool | None = None
    rate_percent: Decimal | None = None
    account_id: str | None = None
    note: str | None = None
    effective_date: date | None = None
    expiry_date: date | None = None
    channel: str | None = None
    risk_band: str | None = None
    product_code: str | None = None
    term: int | None = None
    score: int | None = None
    status: str | None = None
    due_date: date | None = None
    customer_id: str | None = None
    attempts: int | None = None
