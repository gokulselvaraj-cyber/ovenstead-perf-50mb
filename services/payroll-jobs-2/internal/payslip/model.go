package payslip

import "time"

type Payslip struct {
	ID string `json:"id"`
	Reference string `json:"reference"`
	Attempts int `json:"attempts"`
	Priority int `json:"priority"`
	UpdatedAt time.Time `json:"updatedAt"`
	Score int `json:"score"`
	LimitAmount float64 `json:"limitAmount"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
	Status string `json:"status"`
	BranchCode string `json:"branchCode"`
	Term int `json:"term"`
	AccountId string `json:"accountId"`
	Active bool `json:"active"`
	Channel string `json:"channel"`
	FeeAmount float64 `json:"feeAmount"`
	RiskBand string `json:"riskBand"`
	ApprovedBy string `json:"approvedBy"`
	CreatedAt time.Time `json:"createdAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	ReasonCode string `json:"reasonCode"`
	DueDate time.Time `json:"dueDate"`
	ProductCode string `json:"productCode"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	CustomerId string `json:"customerId"`
	Region string `json:"region"`
	ExternalId string `json:"externalId"`
	EffectiveDate time.Time `json:"effectiveDate"`
}
