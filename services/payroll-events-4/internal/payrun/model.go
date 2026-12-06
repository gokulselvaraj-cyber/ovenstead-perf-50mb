package payrun

import "time"

type PayRun struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExternalId string `json:"externalId"`
	Channel string `json:"channel"`
	RatePercent float64 `json:"ratePercent"`
	Attempts int `json:"attempts"`
	Currency string `json:"currency"`
	Term int `json:"term"`
	Priority int `json:"priority"`
	DueDate time.Time `json:"dueDate"`
	Amount float64 `json:"amount"`
	Region string `json:"region"`
	CustomerId string `json:"customerId"`
	ReasonCode string `json:"reasonCode"`
	Note string `json:"note"`
	ProductCode string `json:"productCode"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
	CreatedAt time.Time `json:"createdAt"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	Reference string `json:"reference"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
	BranchCode string `json:"branchCode"`
	Score int `json:"score"`
	Active bool `json:"active"`
}
