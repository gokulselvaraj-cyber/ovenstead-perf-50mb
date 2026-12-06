package liquidityposition

import "time"

type LiquidityPosition struct {
	ID string `json:"id"`
	Region string `json:"region"`
	Currency string `json:"currency"`
	ProductCode string `json:"productCode"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	ExternalId string `json:"externalId"`
	Score int `json:"score"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	LimitAmount float64 `json:"limitAmount"`
	BranchCode string `json:"branchCode"`
	Active bool `json:"active"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RatePercent float64 `json:"ratePercent"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	Amount float64 `json:"amount"`
	ApprovedBy string `json:"approvedBy"`
	DueDate time.Time `json:"dueDate"`
	Attempts int `json:"attempts"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	CustomerId string `json:"customerId"`
}
