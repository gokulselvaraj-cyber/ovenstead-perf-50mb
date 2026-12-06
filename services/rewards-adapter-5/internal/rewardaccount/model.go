package rewardaccount

import "time"

type RewardAccount struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	CustomerId string `json:"customerId"`
	DueDate time.Time `json:"dueDate"`
	Attempts int `json:"attempts"`
	ApprovedBy string `json:"approvedBy"`
	ExternalId string `json:"externalId"`
	Status string `json:"status"`
	FeeAmount float64 `json:"feeAmount"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	Region string `json:"region"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	Score int `json:"score"`
	Channel string `json:"channel"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	Priority int `json:"priority"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Note string `json:"note"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
}
