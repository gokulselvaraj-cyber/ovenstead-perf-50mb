package document

import "time"

type Document struct {
	ID string `json:"id"`
	UpdatedAt time.Time `json:"updatedAt"`
	Attempts int `json:"attempts"`
	CreatedAt time.Time `json:"createdAt"`
	Note string `json:"note"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	RatePercent float64 `json:"ratePercent"`
	Currency string `json:"currency"`
	Score int `json:"score"`
	Priority int `json:"priority"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
	Status string `json:"status"`
	ExpiryDate time.Time `json:"expiryDate"`
	Term int `json:"term"`
	CustomerId string `json:"customerId"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	LimitAmount float64 `json:"limitAmount"`
	FeeAmount float64 `json:"feeAmount"`
	ExternalId string `json:"externalId"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	Active bool `json:"active"`
}
