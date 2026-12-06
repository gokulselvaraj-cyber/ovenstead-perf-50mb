package signature

import "time"

type Signature struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Active bool `json:"active"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	Term int `json:"term"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
	Channel string `json:"channel"`
	Amount float64 `json:"amount"`
	CustomerId string `json:"customerId"`
	Score int `json:"score"`
	LimitAmount float64 `json:"limitAmount"`
	DueDate time.Time `json:"dueDate"`
	Priority int `json:"priority"`
	Currency string `json:"currency"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
	ReasonCode string `json:"reasonCode"`
	ExternalId string `json:"externalId"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	ExpiryDate time.Time `json:"expiryDate"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
}
