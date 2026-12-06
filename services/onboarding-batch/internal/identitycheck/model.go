package identitycheck

import "time"

type IdentityCheck struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	BranchCode string `json:"branchCode"`
	ReasonCode string `json:"reasonCode"`
	Note string `json:"note"`
	Priority int `json:"priority"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExpiryDate time.Time `json:"expiryDate"`
	ApprovedBy string `json:"approvedBy"`
	Region string `json:"region"`
	RiskBand string `json:"riskBand"`
	Status string `json:"status"`
	CustomerId string `json:"customerId"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	CreatedAt time.Time `json:"createdAt"`
	Active bool `json:"active"`
	FeeAmount float64 `json:"feeAmount"`
	ProductCode string `json:"productCode"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	ExternalId string `json:"externalId"`
	LimitAmount float64 `json:"limitAmount"`
	Currency string `json:"currency"`
	Channel string `json:"channel"`
}
