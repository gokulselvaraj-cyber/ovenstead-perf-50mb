package document

import "time"

type Document struct {
	ID string `json:"id"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	Note string `json:"note"`
	EffectiveDate time.Time `json:"effectiveDate"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	ProductCode string `json:"productCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	RatePercent float64 `json:"ratePercent"`
	Currency string `json:"currency"`
	CustomerId string `json:"customerId"`
	ApprovedBy string `json:"approvedBy"`
	Reference string `json:"reference"`
	Score int `json:"score"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	Region string `json:"region"`
	ExpiryDate time.Time `json:"expiryDate"`
	RiskBand string `json:"riskBand"`
	Channel string `json:"channel"`
	ReasonCode string `json:"reasonCode"`
	CreatedAt time.Time `json:"createdAt"`
	ExternalId string `json:"externalId"`
}
