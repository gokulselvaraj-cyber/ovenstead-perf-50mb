package branch

import "time"

type Branch struct {
	ID string `json:"id"`
	Amount float64 `json:"amount"`
	Note string `json:"note"`
	Active bool `json:"active"`
	ExternalId string `json:"externalId"`
	Reference string `json:"reference"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	Status string `json:"status"`
	CustomerId string `json:"customerId"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	RatePercent float64 `json:"ratePercent"`
	LimitAmount float64 `json:"limitAmount"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	Region string `json:"region"`
	Term int `json:"term"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
	FeeAmount float64 `json:"feeAmount"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	Score int `json:"score"`
}
