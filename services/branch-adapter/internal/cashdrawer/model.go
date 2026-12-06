package cashdrawer

import "time"

type CashDrawer struct {
	ID string `json:"id"`
	UpdatedAt time.Time `json:"updatedAt"`
	Priority int `json:"priority"`
	Term int `json:"term"`
	FeeAmount float64 `json:"feeAmount"`
	Attempts int `json:"attempts"`
	ApprovedBy string `json:"approvedBy"`
	CustomerId string `json:"customerId"`
	Note string `json:"note"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	Currency string `json:"currency"`
	ReasonCode string `json:"reasonCode"`
	RiskBand string `json:"riskBand"`
	DueDate time.Time `json:"dueDate"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
	CreatedAt time.Time `json:"createdAt"`
	Channel string `json:"channel"`
	Amount float64 `json:"amount"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
	ExpiryDate time.Time `json:"expiryDate"`
	Score int `json:"score"`
	Active bool `json:"active"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
}
