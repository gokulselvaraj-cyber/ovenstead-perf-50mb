package writeoff

import "time"

type WriteOff struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Region string `json:"region"`
	FeeAmount float64 `json:"feeAmount"`
	ProductCode string `json:"productCode"`
	Reference string `json:"reference"`
	Attempts int `json:"attempts"`
	ApprovedBy string `json:"approvedBy"`
	Term int `json:"term"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Amount float64 `json:"amount"`
	BranchCode string `json:"branchCode"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
	Score int `json:"score"`
	UpdatedAt time.Time `json:"updatedAt"`
	Priority int `json:"priority"`
	ExpiryDate time.Time `json:"expiryDate"`
	LimitAmount float64 `json:"limitAmount"`
	Active bool `json:"active"`
	ReasonCode string `json:"reasonCode"`
	CustomerId string `json:"customerId"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
	CreatedAt time.Time `json:"createdAt"`
	Channel string `json:"channel"`
	Currency string `json:"currency"`
}
