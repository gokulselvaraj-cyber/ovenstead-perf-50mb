"""RetentionRule in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RetentionRule:
    id: str
    reason_code: str | None = None
    status: str | None = None
    effective_date: date | None = None
    attempts: int | None = None
    note: str | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    updated_at: datetime | None = None
    customer_id: str | None = None
    channel: str | None = None
    currency: str | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
    limit_amount: Decimal | None = None
    fee_amount: Decimal | None = None
    term: int | None = None
    amount: Decimal | None = None
    risk_band: str | None = None
    active: bool | None = None
    branch_code: str | None = None
    score: int | None = None
    account_id: str | None = None
    due_date: date | None = None
    external_id: str | None = None
    region: str | None = None
    priority: int | None = None
    reference: str | None = None
