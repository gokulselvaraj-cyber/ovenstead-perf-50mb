package plan

import "time"

type Plan struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	ReasonCode string `json:"reasonCode"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	ProductCode string `json:"productCode"`
	CreatedAt time.Time `json:"createdAt"`
	Currency string `json:"currency"`
	ExternalId string `json:"externalId"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	CustomerId string `json:"customerId"`
	UpdatedAt time.Time `json:"updatedAt"`
	Reference string `json:"reference"`
	Term int `json:"term"`
	Active bool `json:"active"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
	Score int `json:"score"`
	DueDate time.Time `json:"dueDate"`
	BranchCode string `json:"branchCode"`
	RiskBand string `json:"riskBand"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
}
