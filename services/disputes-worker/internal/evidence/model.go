package evidence

import "time"

type Evidence struct {
	ID string `json:"id"`
	ReasonCode string `json:"reasonCode"`
	Channel string `json:"channel"`
	LimitAmount float64 `json:"limitAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Status string `json:"status"`
	Note string `json:"note"`
	Reference string `json:"reference"`
	Currency string `json:"currency"`
	FeeAmount float64 `json:"feeAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	CreatedAt time.Time `json:"createdAt"`
	Attempts int `json:"attempts"`
	UpdatedAt time.Time `json:"updatedAt"`
	Priority int `json:"priority"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	BranchCode string `json:"branchCode"`
	Score int `json:"score"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	CustomerId string `json:"customerId"`
	RiskBand string `json:"riskBand"`
	Active bool `json:"active"`
	ExternalId string `json:"externalId"`
	RatePercent float64 `json:"ratePercent"`
	ApprovedBy string `json:"approvedBy"`
	Term int `json:"term"`
	Region string `json:"region"`
}
