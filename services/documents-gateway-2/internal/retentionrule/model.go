package retentionrule

import "time"

type RetentionRule struct {
	ID string `json:"id"`
	LimitAmount float64 `json:"limitAmount"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	ExpiryDate time.Time `json:"expiryDate"`
	ApprovedBy string `json:"approvedBy"`
	Score int `json:"score"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
	Active bool `json:"active"`
	Note string `json:"note"`
	CustomerId string `json:"customerId"`
	ReasonCode string `json:"reasonCode"`
	Priority int `json:"priority"`
	Channel string `json:"channel"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RatePercent float64 `json:"ratePercent"`
	Amount float64 `json:"amount"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	CreatedAt time.Time `json:"createdAt"`
	ProductCode string `json:"productCode"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	Status string `json:"status"`
	Reference string `json:"reference"`
}
