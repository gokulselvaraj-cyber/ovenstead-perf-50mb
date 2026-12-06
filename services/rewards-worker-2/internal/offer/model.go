package offer

import "time"

type Offer struct {
	ID string `json:"id"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	RatePercent float64 `json:"ratePercent"`
	Active bool `json:"active"`
	Region string `json:"region"`
	Score int `json:"score"`
	CreatedAt time.Time `json:"createdAt"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	ReasonCode string `json:"reasonCode"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	DueDate time.Time `json:"dueDate"`
	AccountId string `json:"accountId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Reference string `json:"reference"`
	FeeAmount float64 `json:"feeAmount"`
	CustomerId string `json:"customerId"`
	Amount float64 `json:"amount"`
	Channel string `json:"channel"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	Attempts int `json:"attempts"`
	Status string `json:"status"`
	Note string `json:"note"`
	Term int `json:"term"`
	ExternalId string `json:"externalId"`
}
