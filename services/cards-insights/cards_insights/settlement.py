"""Settlement in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Settlement:
    id: str
    term: int | None = None
    note: str | None = None
    created_at: datetime | None = None
    reference: str | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    fee_amount: Decimal | None = None
    external_id: str | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    expiry_date: date | None = None
    customer_id: str | None = None
    currency: str | None = None
    account_id: str | None = None
    priority: int | None = None
    score: int | None = None
    updated_at: datetime | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
    channel: str | None = None
    reason_code: str | None = None
    attempts: int | None = None
    status: str | None = None
    rate_percent: Decimal | None = None
    product_code: str | None = None
    due_date: date | None = None
    approved_by: str | None = None
    active: bool | None = None
