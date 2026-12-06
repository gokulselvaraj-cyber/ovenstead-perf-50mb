"""Template in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Template:
    id: str
    updated_at: datetime | None = None
    region: str | None = None
    note: str | None = None
    expiry_date: date | None = None
    account_id: str | None = None
    reference: str | None = None
    customer_id: str | None = None
    due_date: date | None = None
    active: bool | None = None
    term: int | None = None
    currency: str | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    attempts: int | None = None
    priority: int | None = None
    external_id: str | None = None
    created_at: datetime | None = None
    channel: str | None = None
    effective_date: date | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    branch_code: str | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    status: str | None = None
    reason_code: str | None = None
