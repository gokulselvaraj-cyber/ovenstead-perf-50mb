package queue

import "time"

type Queue struct {
	ID string `json:"id"`
	LimitAmount float64 `json:"limitAmount"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	ReasonCode string `json:"reasonCode"`
	Note string `json:"note"`
	Reference string `json:"reference"`
	CustomerId string `json:"customerId"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	Status string `json:"status"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	RiskBand string `json:"riskBand"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	Term int `json:"term"`
	BranchCode string `json:"branchCode"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Amount float64 `json:"amount"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	ExpiryDate time.Time `json:"expiryDate"`
	Score int `json:"score"`
	ExternalId string `json:"externalId"`
	CreatedAt time.Time `json:"createdAt"`
}
