package appointment

import "time"

type Appointment struct {
	ID string `json:"id"`
	Currency string `json:"currency"`
	ReasonCode string `json:"reasonCode"`
	Active bool `json:"active"`
	CustomerId string `json:"customerId"`
	ProductCode string `json:"productCode"`
	CreatedAt time.Time `json:"createdAt"`
	ExternalId string `json:"externalId"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	BranchCode string `json:"branchCode"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
	RiskBand string `json:"riskBand"`
	Amount float64 `json:"amount"`
	Channel string `json:"channel"`
	ExpiryDate time.Time `json:"expiryDate"`
	Reference string `json:"reference"`
	DueDate time.Time `json:"dueDate"`
	LimitAmount float64 `json:"limitAmount"`
	Status string `json:"status"`
	Region string `json:"region"`
	FeeAmount float64 `json:"feeAmount"`
	EffectiveDate time.Time `json:"effectiveDate"`
	AccountId string `json:"accountId"`
	Score int `json:"score"`
	Term int `json:"term"`
	ApprovedBy string `json:"approvedBy"`
	UpdatedAt time.Time `json:"updatedAt"`
}
