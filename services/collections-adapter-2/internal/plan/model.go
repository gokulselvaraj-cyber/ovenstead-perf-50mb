package plan

import "time"

type Plan struct {
	ID string `json:"id"`
	Priority int `json:"priority"`
	DueDate time.Time `json:"dueDate"`
	CustomerId string `json:"customerId"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	Currency string `json:"currency"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	ExternalId string `json:"externalId"`
	Status string `json:"status"`
	Active bool `json:"active"`
	ApprovedBy string `json:"approvedBy"`
	CreatedAt time.Time `json:"createdAt"`
	RiskBand string `json:"riskBand"`
	Reference string `json:"reference"`
	Term int `json:"term"`
	Note string `json:"note"`
	FeeAmount float64 `json:"feeAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Region string `json:"region"`
	ReasonCode string `json:"reasonCode"`
}
