package applicant

import "time"

type Applicant struct {
	ID string `json:"id"`
	Status string `json:"status"`
	Channel string `json:"channel"`
	ExternalId string `json:"externalId"`
	UpdatedAt time.Time `json:"updatedAt"`
	BranchCode string `json:"branchCode"`
	Amount float64 `json:"amount"`
	CreatedAt time.Time `json:"createdAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	ApprovedBy string `json:"approvedBy"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	FeeAmount float64 `json:"feeAmount"`
	LimitAmount float64 `json:"limitAmount"`
	Reference string `json:"reference"`
	RatePercent float64 `json:"ratePercent"`
	RiskBand string `json:"riskBand"`
	Active bool `json:"active"`
	Currency string `json:"currency"`
	Score int `json:"score"`
	Region string `json:"region"`
	Note string `json:"note"`
	CustomerId string `json:"customerId"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	Priority int `json:"priority"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
}
