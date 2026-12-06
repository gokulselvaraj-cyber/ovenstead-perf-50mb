package invitation

import "time"

type Invitation struct {
	ID string `json:"id"`
	ProductCode string `json:"productCode"`
	CreatedAt time.Time `json:"createdAt"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	DueDate time.Time `json:"dueDate"`
	Priority int `json:"priority"`
	Status string `json:"status"`
	LimitAmount float64 `json:"limitAmount"`
	ExternalId string `json:"externalId"`
	AccountId string `json:"accountId"`
	Channel string `json:"channel"`
	ApprovedBy string `json:"approvedBy"`
	Reference string `json:"reference"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	Region string `json:"region"`
	UpdatedAt time.Time `json:"updatedAt"`
	Currency string `json:"currency"`
	RiskBand string `json:"riskBand"`
	Note string `json:"note"`
	Score int `json:"score"`
	Attempts int `json:"attempts"`
	Amount float64 `json:"amount"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
}
