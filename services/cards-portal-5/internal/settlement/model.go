package settlement

import "time"

type Settlement struct {
	ID string `json:"id"`
	ReasonCode string `json:"reasonCode"`
	CreatedAt time.Time `json:"createdAt"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	RatePercent float64 `json:"ratePercent"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	BranchCode string `json:"branchCode"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	Note string `json:"note"`
	CustomerId string `json:"customerId"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	Term int `json:"term"`
	Region string `json:"region"`
	Active bool `json:"active"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	EffectiveDate time.Time `json:"effectiveDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Score int `json:"score"`
	ProductCode string `json:"productCode"`
	ExpiryDate time.Time `json:"expiryDate"`
}
