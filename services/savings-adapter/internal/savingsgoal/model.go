package savingsgoal

import "time"

type SavingsGoal struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	UpdatedAt time.Time `json:"updatedAt"`
	CreatedAt time.Time `json:"createdAt"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	Note string `json:"note"`
	Currency string `json:"currency"`
	Priority int `json:"priority"`
	ExternalId string `json:"externalId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Channel string `json:"channel"`
	ApprovedBy string `json:"approvedBy"`
	Score int `json:"score"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	ExpiryDate time.Time `json:"expiryDate"`
	AccountId string `json:"accountId"`
	CustomerId string `json:"customerId"`
}
