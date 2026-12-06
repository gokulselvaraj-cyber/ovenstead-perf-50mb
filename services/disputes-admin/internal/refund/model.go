package refund

import "time"

type Refund struct {
	ID string `json:"id"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
	Term int `json:"term"`
	Currency string `json:"currency"`
	ProductCode string `json:"productCode"`
	ExternalId string `json:"externalId"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	Note string `json:"note"`
	EffectiveDate time.Time `json:"effectiveDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	Score int `json:"score"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	Region string `json:"region"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	ReasonCode string `json:"reasonCode"`
	RatePercent float64 `json:"ratePercent"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
}
