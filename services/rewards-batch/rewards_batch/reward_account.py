"""RewardAccount in the rewards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RewardAccount:
    id: str
    customer_id: str | None = None
    updated_at: datetime | None = None
    currency: str | None = None
    region: str | None = None
    due_date: date | None = None
    priority: int | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    channel: str | None = None
    limit_amount: Decimal | None = None
    attempts: int | None = None
    external_id: str | None = None
    status: str | None = None
    approved_by: str | None = None
    expiry_date: date | None = None
    risk_band: str | None = None
    effective_date: date | None = None
    reason_code: str | None = None
    rate_percent: Decimal | None = None
    active: bool | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    term: int | None = None
    amount: Decimal | None = None
    branch_code: str | None = None
    product_code: str | None = None
    reference: str | None = None
