package casefile

import "time"

type CaseFile struct {
	ID string `json:"id"`
	RatePercent float64 `json:"ratePercent"`
	Term int `json:"term"`
	CreatedAt time.Time `json:"createdAt"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	CustomerId string `json:"customerId"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	FeeAmount float64 `json:"feeAmount"`
	ExternalId string `json:"externalId"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Score int `json:"score"`
	Region string `json:"region"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	Attempts int `json:"attempts"`
	Channel string `json:"channel"`
	Note string `json:"note"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	Currency string `json:"currency"`
}
