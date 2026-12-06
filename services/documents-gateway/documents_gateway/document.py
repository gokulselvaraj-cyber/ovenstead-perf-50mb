"""Document in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Document:
    id: str
    branch_code: str | None = None
    score: int | None = None
    due_date: date | None = None
    term: int | None = None
    external_id: str | None = None
    risk_band: str | None = None
    created_at: datetime | None = None
    region: str | None = None
    fee_amount: Decimal | None = None
    priority: int | None = None
    rate_percent: Decimal | None = None
    updated_at: datetime | None = None
    product_code: str | None = None
    reference: str | None = None
    status: str | None = None
    active: bool | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    attempts: int | None = None
    note: str | None = None
    reason_code: str | None = None
    effective_date: date | None = None
    amount: Decimal | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    currency: str | None = None
    channel: str | None = None
