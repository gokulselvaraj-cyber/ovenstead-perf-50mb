package refund

import "time"

type Refund struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Status string `json:"status"`
	Active bool `json:"active"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	Term int `json:"term"`
	CreatedAt time.Time `json:"createdAt"`
	Note string `json:"note"`
	Currency string `json:"currency"`
	CustomerId string `json:"customerId"`
	ExternalId string `json:"externalId"`
	Channel string `json:"channel"`
	Score int `json:"score"`
	Amount float64 `json:"amount"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	Attempts int `json:"attempts"`
	RatePercent float64 `json:"ratePercent"`
	ApprovedBy string `json:"approvedBy"`
	FeeAmount float64 `json:"feeAmount"`
	AccountId string `json:"accountId"`
	LimitAmount float64 `json:"limitAmount"`
	Region string `json:"region"`
}
