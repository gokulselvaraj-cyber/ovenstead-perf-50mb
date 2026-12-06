package identitycheck

import "time"

type IdentityCheck struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
	Status string `json:"status"`
	Term int `json:"term"`
	Currency string `json:"currency"`
	CustomerId string `json:"customerId"`
	ReasonCode string `json:"reasonCode"`
	Active bool `json:"active"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RiskBand string `json:"riskBand"`
	Region string `json:"region"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	Score int `json:"score"`
	AccountId string `json:"accountId"`
	Attempts int `json:"attempts"`
	ApprovedBy string `json:"approvedBy"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	ExternalId string `json:"externalId"`
	Note string `json:"note"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
}
