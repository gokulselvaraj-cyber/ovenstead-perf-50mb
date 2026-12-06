package refund

import "time"

type Refund struct {
	ID string `json:"id"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	CustomerId string `json:"customerId"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	Status string `json:"status"`
	BranchCode string `json:"branchCode"`
	DueDate time.Time `json:"dueDate"`
	FeeAmount float64 `json:"feeAmount"`
	Region string `json:"region"`
	UpdatedAt time.Time `json:"updatedAt"`
	AccountId string `json:"accountId"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	ProductCode string `json:"productCode"`
	ExternalId string `json:"externalId"`
	RiskBand string `json:"riskBand"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	Reference string `json:"reference"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	Currency string `json:"currency"`
}
