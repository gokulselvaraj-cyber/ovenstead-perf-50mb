package claim

import "time"

type Claim struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	ExternalId string `json:"externalId"`
	Region string `json:"region"`
	CreatedAt time.Time `json:"createdAt"`
	Channel string `json:"channel"`
	ProductCode string `json:"productCode"`
	LimitAmount float64 `json:"limitAmount"`
	Score int `json:"score"`
	Note string `json:"note"`
	RiskBand string `json:"riskBand"`
	BranchCode string `json:"branchCode"`
	Reference string `json:"reference"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	Amount float64 `json:"amount"`
	Currency string `json:"currency"`
	Active bool `json:"active"`
	CustomerId string `json:"customerId"`
	ApprovedBy string `json:"approvedBy"`
	RatePercent float64 `json:"ratePercent"`
	Priority int `json:"priority"`
	AccountId string `json:"accountId"`
	ReasonCode string `json:"reasonCode"`
	Term int `json:"term"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Status string `json:"status"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
}
