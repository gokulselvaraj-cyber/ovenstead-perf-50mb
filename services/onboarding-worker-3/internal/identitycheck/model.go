package identitycheck

import "time"

type IdentityCheck struct {
	ID string `json:"id"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Score int `json:"score"`
	Status string `json:"status"`
	ExternalId string `json:"externalId"`
	RiskBand string `json:"riskBand"`
	UpdatedAt time.Time `json:"updatedAt"`
	Attempts int `json:"attempts"`
	Term int `json:"term"`
	Priority int `json:"priority"`
	Region string `json:"region"`
	Reference string `json:"reference"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	ReasonCode string `json:"reasonCode"`
	BranchCode string `json:"branchCode"`
	CustomerId string `json:"customerId"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	Channel string `json:"channel"`
	ExpiryDate time.Time `json:"expiryDate"`
	Note string `json:"note"`
	Amount float64 `json:"amount"`
	ApprovedBy string `json:"approvedBy"`
}
