package rewardaccount

import "time"

type RewardAccount struct {
	ID string `json:"id"`
	Priority int `json:"priority"`
	Status string `json:"status"`
	Active bool `json:"active"`
	CreatedAt time.Time `json:"createdAt"`
	Reference string `json:"reference"`
	Currency string `json:"currency"`
	Term int `json:"term"`
	Attempts int `json:"attempts"`
	CustomerId string `json:"customerId"`
	ReasonCode string `json:"reasonCode"`
	BranchCode string `json:"branchCode"`
	RiskBand string `json:"riskBand"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	Amount float64 `json:"amount"`
	ExpiryDate time.Time `json:"expiryDate"`
	ProductCode string `json:"productCode"`
	ExternalId string `json:"externalId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RatePercent float64 `json:"ratePercent"`
	Score int `json:"score"`
	UpdatedAt time.Time `json:"updatedAt"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	DueDate time.Time `json:"dueDate"`
	ApprovedBy string `json:"approvedBy"`
	Region string `json:"region"`
}
