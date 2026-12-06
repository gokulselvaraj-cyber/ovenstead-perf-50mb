package refund

import "time"

type Refund struct {
	ID string `json:"id"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	Amount float64 `json:"amount"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	Reference string `json:"reference"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	ExpiryDate time.Time `json:"expiryDate"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	EffectiveDate time.Time `json:"effectiveDate"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	Currency string `json:"currency"`
	Status string `json:"status"`
	UpdatedAt time.Time `json:"updatedAt"`
	Score int `json:"score"`
}
