package referral

import "time"

type Referral struct {
	ID string `json:"id"`
	Note string `json:"note"`
	UpdatedAt time.Time `json:"updatedAt"`
	ApprovedBy string `json:"approvedBy"`
	ExternalId string `json:"externalId"`
	BranchCode string `json:"branchCode"`
	Amount float64 `json:"amount"`
	DueDate time.Time `json:"dueDate"`
	CreatedAt time.Time `json:"createdAt"`
	Currency string `json:"currency"`
	ExpiryDate time.Time `json:"expiryDate"`
	Reference string `json:"reference"`
	Term int `json:"term"`
	CustomerId string `json:"customerId"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	Status string `json:"status"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ProductCode string `json:"productCode"`
	RatePercent float64 `json:"ratePercent"`
	FeeAmount float64 `json:"feeAmount"`
	Active bool `json:"active"`
	Region string `json:"region"`
	ReasonCode string `json:"reasonCode"`
	Score int `json:"score"`
	LimitAmount float64 `json:"limitAmount"`
	Channel string `json:"channel"`
	AccountId string `json:"accountId"`
}
