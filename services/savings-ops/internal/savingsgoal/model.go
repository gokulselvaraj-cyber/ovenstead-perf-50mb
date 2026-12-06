package savingsgoal

import "time"

type SavingsGoal struct {
	ID string `json:"id"`
	Score int `json:"score"`
	Active bool `json:"active"`
	Region string `json:"region"`
	ApprovedBy string `json:"approvedBy"`
	ProductCode string `json:"productCode"`
	LimitAmount float64 `json:"limitAmount"`
	BranchCode string `json:"branchCode"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RatePercent float64 `json:"ratePercent"`
	Reference string `json:"reference"`
	Priority int `json:"priority"`
	Attempts int `json:"attempts"`
	Amount float64 `json:"amount"`
	CreatedAt time.Time `json:"createdAt"`
	ExternalId string `json:"externalId"`
	AccountId string `json:"accountId"`
	ReasonCode string `json:"reasonCode"`
	Note string `json:"note"`
	ExpiryDate time.Time `json:"expiryDate"`
	CustomerId string `json:"customerId"`
	DueDate time.Time `json:"dueDate"`
	RiskBand string `json:"riskBand"`
	Term int `json:"term"`
	Status string `json:"status"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	FeeAmount float64 `json:"feeAmount"`
}
