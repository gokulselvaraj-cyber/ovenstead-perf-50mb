package retentionrule

import "time"

type RetentionRule struct {
	ID string `json:"id"`
	LimitAmount float64 `json:"limitAmount"`
	Amount float64 `json:"amount"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	Channel string `json:"channel"`
	Score int `json:"score"`
	Currency string `json:"currency"`
	ApprovedBy string `json:"approvedBy"`
	RatePercent float64 `json:"ratePercent"`
	CreatedAt time.Time `json:"createdAt"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	ReasonCode string `json:"reasonCode"`
	Region string `json:"region"`
	DueDate time.Time `json:"dueDate"`
	Reference string `json:"reference"`
	ProductCode string `json:"productCode"`
	Term int `json:"term"`
	ExternalId string `json:"externalId"`
	Attempts int `json:"attempts"`
	Note string `json:"note"`
	ExpiryDate time.Time `json:"expiryDate"`
	Status string `json:"status"`
	AccountId string `json:"accountId"`
	FeeAmount float64 `json:"feeAmount"`
	CustomerId string `json:"customerId"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Active bool `json:"active"`
}
