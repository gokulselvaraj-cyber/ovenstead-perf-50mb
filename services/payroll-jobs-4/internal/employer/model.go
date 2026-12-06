package employer

import "time"

type Employer struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Amount float64 `json:"amount"`
	Score int `json:"score"`
	Priority int `json:"priority"`
	Channel string `json:"channel"`
	Region string `json:"region"`
	CustomerId string `json:"customerId"`
	Note string `json:"note"`
	Currency string `json:"currency"`
	AccountId string `json:"accountId"`
	RiskBand string `json:"riskBand"`
	CreatedAt time.Time `json:"createdAt"`
	ReasonCode string `json:"reasonCode"`
	Attempts int `json:"attempts"`
	LimitAmount float64 `json:"limitAmount"`
	ProductCode string `json:"productCode"`
	Active bool `json:"active"`
	RatePercent float64 `json:"ratePercent"`
	Reference string `json:"reference"`
	Status string `json:"status"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	EffectiveDate time.Time `json:"effectiveDate"`
	ApprovedBy string `json:"approvedBy"`
	ExternalId string `json:"externalId"`
	DueDate time.Time `json:"dueDate"`
}
