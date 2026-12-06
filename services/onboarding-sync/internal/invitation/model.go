package invitation

import "time"

type Invitation struct {
	ID string `json:"id"`
	Attempts int `json:"attempts"`
	Term int `json:"term"`
	Score int `json:"score"`
	BranchCode string `json:"branchCode"`
	Amount float64 `json:"amount"`
	ReasonCode string `json:"reasonCode"`
	CustomerId string `json:"customerId"`
	CreatedAt time.Time `json:"createdAt"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	UpdatedAt time.Time `json:"updatedAt"`
	Channel string `json:"channel"`
	Region string `json:"region"`
	ProductCode string `json:"productCode"`
	DueDate time.Time `json:"dueDate"`
	Priority int `json:"priority"`
	Reference string `json:"reference"`
	ExpiryDate time.Time `json:"expiryDate"`
	RiskBand string `json:"riskBand"`
	Note string `json:"note"`
	RatePercent float64 `json:"ratePercent"`
	Status string `json:"status"`
	Active bool `json:"active"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	EffectiveDate time.Time `json:"effectiveDate"`
}
