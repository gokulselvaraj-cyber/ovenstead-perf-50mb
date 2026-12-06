"""RetentionRule in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RetentionRule:
    id: str
    reason_code: str | None = None
    channel: str | None = None
    branch_code: str | None = None
    limit_amount: Decimal | None = None
    reference: str | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    score: int | None = None
    currency: str | None = None
    product_code: str | None = None
    customer_id: str | None = None
    account_id: str | None = None
    external_id: str | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
    active: bool | None = None
    effective_date: date | None = None
    approved_by: str | None = None
    priority: int | None = None
    fee_amount: Decimal | None = None
    status: str | None = None
    note: str | None = None
    expiry_date: date | None = None
    due_date: date | None = None
    term: int | None = None
    updated_at: datetime | None = None
    attempts: int | None = None
    region: str | None = None
