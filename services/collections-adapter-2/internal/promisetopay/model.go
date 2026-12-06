package promisetopay

import "time"

type PromiseToPay struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	Amount float64 `json:"amount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
	CustomerId string `json:"customerId"`
	ExternalId string `json:"externalId"`
	Note string `json:"note"`
	RiskBand string `json:"riskBand"`
	ReasonCode string `json:"reasonCode"`
	Priority int `json:"priority"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	AccountId string `json:"accountId"`
	Channel string `json:"channel"`
	LimitAmount float64 `json:"limitAmount"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	Status string `json:"status"`
	DueDate time.Time `json:"dueDate"`
	ApprovedBy string `json:"approvedBy"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	Attempts int `json:"attempts"`
}
