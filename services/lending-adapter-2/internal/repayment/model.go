package repayment

import "time"

type Repayment struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	RatePercent float64 `json:"ratePercent"`
	RiskBand string `json:"riskBand"`
	ReasonCode string `json:"reasonCode"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	ApprovedBy string `json:"approvedBy"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	Priority int `json:"priority"`
	Channel string `json:"channel"`
	Term int `json:"term"`
	Amount float64 `json:"amount"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	Region string `json:"region"`
	Score int `json:"score"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	DueDate time.Time `json:"dueDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	CreatedAt time.Time `json:"createdAt"`
	Currency string `json:"currency"`
	Note string `json:"note"`
	ExternalId string `json:"externalId"`
}
