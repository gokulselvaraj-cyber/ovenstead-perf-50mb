"""CashDrawer in the branch domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class CashDrawer:
    id: str
    limit_amount: Decimal | None = None
    priority: int | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    reason_code: str | None = None
    branch_code: str | None = None
    active: bool | None = None
    expiry_date: date | None = None
    currency: str | None = None
    due_date: date | None = None
    reference: str | None = None
    channel: str | None = None
    risk_band: str | None = None
    approved_by: str | None = None
    customer_id: str | None = None
    amount: Decimal | None = None
    external_id: str | None = None
    region: str | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    attempts: int | None = None
    note: str | None = None
    created_at: datetime | None = None
    status: str | None = None
    term: int | None = None
    effective_date: date | None = None
    updated_at: datetime | None = None
    account_id: str | None = None
