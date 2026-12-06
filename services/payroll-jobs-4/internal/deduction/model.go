package deduction

import "time"

type Deduction struct {
	ID string `json:"id"`
	BranchCode string `json:"branchCode"`
	ExternalId string `json:"externalId"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	Currency string `json:"currency"`
	Active bool `json:"active"`
	Term int `json:"term"`
	ApprovedBy string `json:"approvedBy"`
	Channel string `json:"channel"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Score int `json:"score"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	ReasonCode string `json:"reasonCode"`
	Note string `json:"note"`
	CustomerId string `json:"customerId"`
	RatePercent float64 `json:"ratePercent"`
}
