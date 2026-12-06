package evidence

import "time"

type Evidence struct {
	ID string `json:"id"`
	ExternalId string `json:"externalId"`
	Score int `json:"score"`
	Currency string `json:"currency"`
	Region string `json:"region"`
	RiskBand string `json:"riskBand"`
	AccountId string `json:"accountId"`
	Status string `json:"status"`
	ExpiryDate time.Time `json:"expiryDate"`
	RatePercent float64 `json:"ratePercent"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	UpdatedAt time.Time `json:"updatedAt"`
	Amount float64 `json:"amount"`
	BranchCode string `json:"branchCode"`
	ProductCode string `json:"productCode"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	Reference string `json:"reference"`
	CreatedAt time.Time `json:"createdAt"`
	Attempts int `json:"attempts"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	Note string `json:"note"`
}
