package promisetopay

import "time"

type PromiseToPay struct {
	ID string `json:"id"`
	RiskBand string `json:"riskBand"`
	Reference string `json:"reference"`
	RatePercent float64 `json:"ratePercent"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Region string `json:"region"`
	Active bool `json:"active"`
	ApprovedBy string `json:"approvedBy"`
	Priority int `json:"priority"`
	ExpiryDate time.Time `json:"expiryDate"`
	CreatedAt time.Time `json:"createdAt"`
	ExternalId string `json:"externalId"`
	DueDate time.Time `json:"dueDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	Note string `json:"note"`
	LimitAmount float64 `json:"limitAmount"`
	CustomerId string `json:"customerId"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	Score int `json:"score"`
	Status string `json:"status"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
}
