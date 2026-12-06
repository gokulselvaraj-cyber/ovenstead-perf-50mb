package addressproof

import "time"

type AddressProof struct {
	ID string `json:"id"`
	ExpiryDate time.Time `json:"expiryDate"`
	BranchCode string `json:"branchCode"`
	Region string `json:"region"`
	CustomerId string `json:"customerId"`
	CreatedAt time.Time `json:"createdAt"`
	Term int `json:"term"`
	ReasonCode string `json:"reasonCode"`
	ProductCode string `json:"productCode"`
	Score int `json:"score"`
	Currency string `json:"currency"`
	LimitAmount float64 `json:"limitAmount"`
	ApprovedBy string `json:"approvedBy"`
	Status string `json:"status"`
	ExternalId string `json:"externalId"`
	FeeAmount float64 `json:"feeAmount"`
	Priority int `json:"priority"`
	Active bool `json:"active"`
	DueDate time.Time `json:"dueDate"`
	AccountId string `json:"accountId"`
	Reference string `json:"reference"`
	EffectiveDate time.Time `json:"effectiveDate"`
	Attempts int `json:"attempts"`
	UpdatedAt time.Time `json:"updatedAt"`
	Amount float64 `json:"amount"`
	RatePercent float64 `json:"ratePercent"`
	Note string `json:"note"`
	Channel string `json:"channel"`
	RiskBand string `json:"riskBand"`
}
