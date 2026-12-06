package payrun

import "time"

type PayRun struct {
	ID string `json:"id"`
	CreatedAt time.Time `json:"createdAt"`
	ReasonCode string `json:"reasonCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Currency string `json:"currency"`
	Reference string `json:"reference"`
	CustomerId string `json:"customerId"`
	Priority int `json:"priority"`
	FeeAmount float64 `json:"feeAmount"`
	Amount float64 `json:"amount"`
	Term int `json:"term"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
	ProductCode string `json:"productCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	BranchCode string `json:"branchCode"`
	LimitAmount float64 `json:"limitAmount"`
	RiskBand string `json:"riskBand"`
	ExternalId string `json:"externalId"`
	Score int `json:"score"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	Status string `json:"status"`
	ApprovedBy string `json:"approvedBy"`
	Region string `json:"region"`
	ExpiryDate time.Time `json:"expiryDate"`
}
