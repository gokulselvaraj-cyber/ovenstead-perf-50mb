package netting

import "time"

type Netting struct {
	ID string `json:"id"`
	Status string `json:"status"`
	CustomerId string `json:"customerId"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	Term int `json:"term"`
	Currency string `json:"currency"`
	RiskBand string `json:"riskBand"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	Score int `json:"score"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	DueDate time.Time `json:"dueDate"`
	Active bool `json:"active"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
	ReasonCode string `json:"reasonCode"`
	Priority int `json:"priority"`
	BranchCode string `json:"branchCode"`
	LimitAmount float64 `json:"limitAmount"`
	Amount float64 `json:"amount"`
	Region string `json:"region"`
}
