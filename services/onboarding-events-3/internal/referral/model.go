package referral

import "time"

type Referral struct {
	ID string `json:"id"`
	Status string `json:"status"`
	RiskBand string `json:"riskBand"`
	Note string `json:"note"`
	CustomerId string `json:"customerId"`
	Score int `json:"score"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
	Term int `json:"term"`
	FeeAmount float64 `json:"feeAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
	ExpiryDate time.Time `json:"expiryDate"`
	ReasonCode string `json:"reasonCode"`
	Active bool `json:"active"`
	AccountId string `json:"accountId"`
	BranchCode string `json:"branchCode"`
	UpdatedAt time.Time `json:"updatedAt"`
	RatePercent float64 `json:"ratePercent"`
	Region string `json:"region"`
	CreatedAt time.Time `json:"createdAt"`
	Amount float64 `json:"amount"`
	ProductCode string `json:"productCode"`
	DueDate time.Time `json:"dueDate"`
	LimitAmount float64 `json:"limitAmount"`
	Priority int `json:"priority"`
	Reference string `json:"reference"`
	Channel string `json:"channel"`
}
