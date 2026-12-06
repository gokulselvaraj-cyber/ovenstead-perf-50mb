package template

import "time"

type Template struct {
	ID string `json:"id"`
	CreatedAt time.Time `json:"createdAt"`
	FeeAmount float64 `json:"feeAmount"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	Active bool `json:"active"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	Score int `json:"score"`
	Currency string `json:"currency"`
	ExternalId string `json:"externalId"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	BranchCode string `json:"branchCode"`
	Reference string `json:"reference"`
	ApprovedBy string `json:"approvedBy"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	RatePercent float64 `json:"ratePercent"`
	AccountId string `json:"accountId"`
	LimitAmount float64 `json:"limitAmount"`
	ReasonCode string `json:"reasonCode"`
	Priority int `json:"priority"`
	UpdatedAt time.Time `json:"updatedAt"`
	Status string `json:"status"`
	ExpiryDate time.Time `json:"expiryDate"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
}
