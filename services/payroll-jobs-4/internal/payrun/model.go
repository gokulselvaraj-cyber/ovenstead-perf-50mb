package payrun

import "time"

type PayRun struct {
	ID string `json:"id"`
	Active bool `json:"active"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	Note string `json:"note"`
	DueDate time.Time `json:"dueDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	Amount float64 `json:"amount"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	LimitAmount float64 `json:"limitAmount"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	RatePercent float64 `json:"ratePercent"`
	Status string `json:"status"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	ReasonCode string `json:"reasonCode"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	AccountId string `json:"accountId"`
	CustomerId string `json:"customerId"`
	Currency string `json:"currency"`
	Score int `json:"score"`
}
