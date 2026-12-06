"""Premium in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Premium:
    id: str
    priority: int | None = None
    rate_percent: Decimal | None = None
    risk_band: str | None = None
    status: str | None = None
    score: int | None = None
    currency: str | None = None
    attempts: int | None = None
    region: str | None = None
    created_at: datetime | None = None
    updated_at: datetime | None = None
    reason_code: str | None = None
    product_code: str | None = None
    channel: str | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    due_date: date | None = None
    active: bool | None = None
    effective_date: date | None = None
    customer_id: str | None = None
    external_id: str | None = None
    account_id: str | None = None
    reference: str | None = None
    approved_by: str | None = None
    expiry_date: date | None = None
    note: str | None = None
    term: int | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
