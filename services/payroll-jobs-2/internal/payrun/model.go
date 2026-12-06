package payrun

import "time"

type PayRun struct {
	ID string `json:"id"`
	ApprovedBy string `json:"approvedBy"`
	Status string `json:"status"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Term int `json:"term"`
	Note string `json:"note"`
	ExpiryDate time.Time `json:"expiryDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	CustomerId string `json:"customerId"`
	LimitAmount float64 `json:"limitAmount"`
	Channel string `json:"channel"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	RatePercent float64 `json:"ratePercent"`
	CreatedAt time.Time `json:"createdAt"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	Priority int `json:"priority"`
}
