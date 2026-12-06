package signature

import "time"

type Signature struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	LimitAmount float64 `json:"limitAmount"`
	Region string `json:"region"`
	CustomerId string `json:"customerId"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	Attempts int `json:"attempts"`
	BranchCode string `json:"branchCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	UpdatedAt time.Time `json:"updatedAt"`
	Currency string `json:"currency"`
	ProductCode string `json:"productCode"`
	CreatedAt time.Time `json:"createdAt"`
	FeeAmount float64 `json:"feeAmount"`
	Active bool `json:"active"`
	Channel string `json:"channel"`
	ApprovedBy string `json:"approvedBy"`
	Score int `json:"score"`
	RatePercent float64 `json:"ratePercent"`
	ExpiryDate time.Time `json:"expiryDate"`
	Reference string `json:"reference"`
	Status string `json:"status"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
	Amount float64 `json:"amount"`
}
