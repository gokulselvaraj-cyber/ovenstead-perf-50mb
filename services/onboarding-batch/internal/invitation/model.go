package invitation

import "time"

type Invitation struct {
	ID string `json:"id"`
	ProductCode string `json:"productCode"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	CustomerId string `json:"customerId"`
	Channel string `json:"channel"`
	RatePercent float64 `json:"ratePercent"`
	Priority int `json:"priority"`
	Score int `json:"score"`
	DueDate time.Time `json:"dueDate"`
	LimitAmount float64 `json:"limitAmount"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	Status string `json:"status"`
	UpdatedAt time.Time `json:"updatedAt"`
	ReasonCode string `json:"reasonCode"`
	Note string `json:"note"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	FeeAmount float64 `json:"feeAmount"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Attempts int `json:"attempts"`
	Active bool `json:"active"`
	CreatedAt time.Time `json:"createdAt"`
}
