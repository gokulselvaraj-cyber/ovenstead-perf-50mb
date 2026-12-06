"""Template in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Template:
    id: str
    due_date: date | None = None
    approved_by: str | None = None
    score: int | None = None
    amount: Decimal | None = None
    updated_at: datetime | None = None
    currency: str | None = None
    expiry_date: date | None = None
    fee_amount: Decimal | None = None
    reference: str | None = None
    product_code: str | None = None
    risk_band: str | None = None
    region: str | None = None
    term: int | None = None
    rate_percent: Decimal | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    customer_id: str | None = None
    attempts: int | None = None
    note: str | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    active: bool | None = None
    channel: str | None = None
    external_id: str | None = None
    status: str | None = None
    priority: int | None = None
    reason_code: str | None = None
    branch_code: str | None = None
