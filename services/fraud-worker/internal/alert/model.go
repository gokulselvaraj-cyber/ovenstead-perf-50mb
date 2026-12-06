package alert

import "time"

type Alert struct {
	ID string `json:"id"`
	LimitAmount float64 `json:"limitAmount"`
	FeeAmount float64 `json:"feeAmount"`
	ReasonCode string `json:"reasonCode"`
	CustomerId string `json:"customerId"`
	UpdatedAt time.Time `json:"updatedAt"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	Score int `json:"score"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Amount float64 `json:"amount"`
	Term int `json:"term"`
	Status string `json:"status"`
	ApprovedBy string `json:"approvedBy"`
	Attempts int `json:"attempts"`
	Region string `json:"region"`
	Active bool `json:"active"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	Currency string `json:"currency"`
	CreatedAt time.Time `json:"createdAt"`
	AccountId string `json:"accountId"`
	ProductCode string `json:"productCode"`
	DueDate time.Time `json:"dueDate"`
	BranchCode string `json:"branchCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	RiskBand string `json:"riskBand"`
	Note string `json:"note"`
	RatePercent float64 `json:"ratePercent"`
}
