package savingsgoal

import "time"

type SavingsGoal struct {
	ID string `json:"id"`
	DueDate time.Time `json:"dueDate"`
	Reference string `json:"reference"`
	ReasonCode string `json:"reasonCode"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	ProductCode string `json:"productCode"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	Status string `json:"status"`
	Priority int `json:"priority"`
	RiskBand string `json:"riskBand"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Score int `json:"score"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	Amount float64 `json:"amount"`
	Term int `json:"term"`
	CreatedAt time.Time `json:"createdAt"`
	Active bool `json:"active"`
	Attempts int `json:"attempts"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	Region string `json:"region"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	CustomerId string `json:"customerId"`
	RatePercent float64 `json:"ratePercent"`
}
