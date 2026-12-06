package contactattempt

import "time"

type ContactAttempt struct {
	ID string `json:"id"`
	FeeAmount float64 `json:"feeAmount"`
	Status string `json:"status"`
	Score int `json:"score"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	UpdatedAt time.Time `json:"updatedAt"`
	Term int `json:"term"`
	LimitAmount float64 `json:"limitAmount"`
	Attempts int `json:"attempts"`
	AccountId string `json:"accountId"`
	ReasonCode string `json:"reasonCode"`
	EffectiveDate time.Time `json:"effectiveDate"`
	RiskBand string `json:"riskBand"`
	RatePercent float64 `json:"ratePercent"`
	ExpiryDate time.Time `json:"expiryDate"`
	Priority int `json:"priority"`
	Reference string `json:"reference"`
	ExternalId string `json:"externalId"`
	ApprovedBy string `json:"approvedBy"`
	Region string `json:"region"`
	BranchCode string `json:"branchCode"`
	Currency string `json:"currency"`
	Amount float64 `json:"amount"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	CreatedAt time.Time `json:"createdAt"`
	CustomerId string `json:"customerId"`
	ProductCode string `json:"productCode"`
}
