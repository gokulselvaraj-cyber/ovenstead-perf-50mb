"""ReconBreak in the reconciliation domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class ReconBreak:
    id: str
    limit_amount: Decimal | None = None
    priority: int | None = None
    effective_date: date | None = None
    due_date: date | None = None
    reason_code: str | None = None
    rate_percent: Decimal | None = None
    updated_at: datetime | None = None
    product_code: str | None = None
    risk_band: str | None = None
    region: str | None = None
    term: int | None = None
    fee_amount: Decimal | None = None
    external_id: str | None = None
    branch_code: str | None = None
    channel: str | None = None
    currency: str | None = None
    active: bool | None = None
    attempts: int | None = None
    created_at: datetime | None = None
    reference: str | None = None
    approved_by: str | None = None
    account_id: str | None = None
    amount: Decimal | None = None
    customer_id: str | None = None
    score: int | None = None
    expiry_date: date | None = None
    status: str | None = None
    note: str | None = None
