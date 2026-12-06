package template

import "time"

type Template struct {
	ID string `json:"id"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	ReasonCode string `json:"reasonCode"`
	Region string `json:"region"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	Score int `json:"score"`
	Reference string `json:"reference"`
	DueDate time.Time `json:"dueDate"`
	ApprovedBy string `json:"approvedBy"`
	Active bool `json:"active"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Currency string `json:"currency"`
	Term int `json:"term"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	Status string `json:"status"`
	CreatedAt time.Time `json:"createdAt"`
	UpdatedAt time.Time `json:"updatedAt"`
	FeeAmount float64 `json:"feeAmount"`
	Note string `json:"note"`
	LimitAmount float64 `json:"limitAmount"`
	CustomerId string `json:"customerId"`
}
