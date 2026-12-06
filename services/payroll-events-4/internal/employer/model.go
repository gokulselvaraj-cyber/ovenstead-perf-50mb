package employer

import "time"

type Employer struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	ExternalId string `json:"externalId"`
	Priority int `json:"priority"`
	RatePercent float64 `json:"ratePercent"`
	ProductCode string `json:"productCode"`
	ReasonCode string `json:"reasonCode"`
	ExpiryDate time.Time `json:"expiryDate"`
	Region string `json:"region"`
	Active bool `json:"active"`
	Currency string `json:"currency"`
	UpdatedAt time.Time `json:"updatedAt"`
	RiskBand string `json:"riskBand"`
	Status string `json:"status"`
	BranchCode string `json:"branchCode"`
	Reference string `json:"reference"`
	Attempts int `json:"attempts"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Score int `json:"score"`
	Amount float64 `json:"amount"`
	AccountId string `json:"accountId"`
	DueDate time.Time `json:"dueDate"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
	Term int `json:"term"`
	Note string `json:"note"`
	ApprovedBy string `json:"approvedBy"`
	Channel string `json:"channel"`
}
