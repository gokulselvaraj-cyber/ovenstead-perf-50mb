package bundle

import "time"

type Bundle struct {
	ID string `json:"id"`
	BranchCode string `json:"branchCode"`
	ReasonCode string `json:"reasonCode"`
	Active bool `json:"active"`
	Region string `json:"region"`
	Status string `json:"status"`
	FeeAmount float64 `json:"feeAmount"`
	ApprovedBy string `json:"approvedBy"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	Note string `json:"note"`
	Score int `json:"score"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	CreatedAt time.Time `json:"createdAt"`
	ProductCode string `json:"productCode"`
	CustomerId string `json:"customerId"`
	Currency string `json:"currency"`
	DueDate time.Time `json:"dueDate"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	Reference string `json:"reference"`
}
