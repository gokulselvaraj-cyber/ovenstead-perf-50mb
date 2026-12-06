package payslip

import "time"

type Payslip struct {
	ID string `json:"id"`
	ExternalId string `json:"externalId"`
	ProductCode string `json:"productCode"`
	Channel string `json:"channel"`
	Term int `json:"term"`
	ExpiryDate time.Time `json:"expiryDate"`
	LimitAmount float64 `json:"limitAmount"`
	AccountId string `json:"accountId"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	DueDate time.Time `json:"dueDate"`
	CustomerId string `json:"customerId"`
	FeeAmount float64 `json:"feeAmount"`
	CreatedAt time.Time `json:"createdAt"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Note string `json:"note"`
	ReasonCode string `json:"reasonCode"`
	Score int `json:"score"`
	ApprovedBy string `json:"approvedBy"`
	Status string `json:"status"`
	Active bool `json:"active"`
	RiskBand string `json:"riskBand"`
	Region string `json:"region"`
	Priority int `json:"priority"`
	BranchCode string `json:"branchCode"`
	RatePercent float64 `json:"ratePercent"`
	Currency string `json:"currency"`
	Reference string `json:"reference"`
	UpdatedAt time.Time `json:"updatedAt"`
}
