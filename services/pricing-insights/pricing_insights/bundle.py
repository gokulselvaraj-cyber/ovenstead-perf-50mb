"""Bundle in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Bundle:
    id: str
    reason_code: str | None = None
    product_code: str | None = None
    channel: str | None = None
    external_id: str | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    approved_by: str | None = None
    status: str | None = None
    created_at: datetime | None = None
    risk_band: str | None = None
    active: bool | None = None
    currency: str | None = None
    priority: int | None = None
    limit_amount: Decimal | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    customer_id: str | None = None
    score: int | None = None
    branch_code: str | None = None
    updated_at: datetime | None = None
    effective_date: date | None = None
    reference: str | None = None
    term: int | None = None
    attempts: int | None = None
    account_id: str | None = None
    expiry_date: date | None = None
    region: str | None = None
