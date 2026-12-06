"""Rule in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Rule:
    id: str
    updated_at: datetime | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    fee_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    channel: str | None = None
    risk_band: str | None = None
    priority: int | None = None
    note: str | None = None
    account_id: str | None = None
    external_id: str | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
    active: bool | None = None
    score: int | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    product_code: str | None = None
    term: int | None = None
    reference: str | None = None
    expiry_date: date | None = None
    attempts: int | None = None
    created_at: datetime | None = None
    status: str | None = None
    effective_date: date | None = None
    currency: str | None = None
    approved_by: str | None = None
