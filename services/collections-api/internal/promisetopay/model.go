package promisetopay

import "time"

type PromiseToPay struct {
	ID string `json:"id"`
	Amount float64 `json:"amount"`
	CustomerId string `json:"customerId"`
	ExpiryDate time.Time `json:"expiryDate"`
	Status string `json:"status"`
	Reference string `json:"reference"`
	ApprovedBy string `json:"approvedBy"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	BranchCode string `json:"branchCode"`
	ReasonCode string `json:"reasonCode"`
	Currency string `json:"currency"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	UpdatedAt time.Time `json:"updatedAt"`
	Term int `json:"term"`
	Region string `json:"region"`
	Priority int `json:"priority"`
	Attempts int `json:"attempts"`
	ExternalId string `json:"externalId"`
	RatePercent float64 `json:"ratePercent"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	Score int `json:"score"`
	FeeAmount float64 `json:"feeAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	CreatedAt time.Time `json:"createdAt"`
	DueDate time.Time `json:"dueDate"`
	AccountId string `json:"accountId"`
}
