package referral

import "time"

type Referral struct {
	ID string `json:"id"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	ExternalId string `json:"externalId"`
	Note string `json:"note"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	CustomerId string `json:"customerId"`
	Active bool `json:"active"`
	CreatedAt time.Time `json:"createdAt"`
	Reference string `json:"reference"`
	Term int `json:"term"`
	Region string `json:"region"`
	EffectiveDate time.Time `json:"effectiveDate"`
	BranchCode string `json:"branchCode"`
	AccountId string `json:"accountId"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	DueDate time.Time `json:"dueDate"`
	ReasonCode string `json:"reasonCode"`
	ProductCode string `json:"productCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	Status string `json:"status"`
	Attempts int `json:"attempts"`
	RiskBand string `json:"riskBand"`
}
