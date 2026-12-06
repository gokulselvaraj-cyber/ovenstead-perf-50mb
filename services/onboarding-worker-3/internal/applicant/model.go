package applicant

import "time"

type Applicant struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Reference string `json:"reference"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	ProductCode string `json:"productCode"`
	RatePercent float64 `json:"ratePercent"`
	UpdatedAt time.Time `json:"updatedAt"`
	Channel string `json:"channel"`
	BranchCode string `json:"branchCode"`
	Note string `json:"note"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Currency string `json:"currency"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
	AccountId string `json:"accountId"`
	Active bool `json:"active"`
	ExternalId string `json:"externalId"`
	Term int `json:"term"`
	Status string `json:"status"`
	CustomerId string `json:"customerId"`
	LimitAmount float64 `json:"limitAmount"`
	ExpiryDate time.Time `json:"expiryDate"`
	CreatedAt time.Time `json:"createdAt"`
	Region string `json:"region"`
	ApprovedBy string `json:"approvedBy"`
	RiskBand string `json:"riskBand"`
	Priority int `json:"priority"`
	Score int `json:"score"`
}
