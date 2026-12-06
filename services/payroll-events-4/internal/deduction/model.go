package deduction

import "time"

type Deduction struct {
	ID string `json:"id"`
	Region string `json:"region"`
	Score int `json:"score"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	LimitAmount float64 `json:"limitAmount"`
	Note string `json:"note"`
	CustomerId string `json:"customerId"`
	DueDate time.Time `json:"dueDate"`
	Active bool `json:"active"`
	ReasonCode string `json:"reasonCode"`
	Reference string `json:"reference"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Amount float64 `json:"amount"`
	Term int `json:"term"`
	Currency string `json:"currency"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	ApprovedBy string `json:"approvedBy"`
	Priority int `json:"priority"`
	CreatedAt time.Time `json:"createdAt"`
	Status string `json:"status"`
}
