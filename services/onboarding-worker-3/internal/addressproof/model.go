package addressproof

import "time"

type AddressProof struct {
	ID string `json:"id"`
	CustomerId string `json:"customerId"`
	UpdatedAt time.Time `json:"updatedAt"`
	ExpiryDate time.Time `json:"expiryDate"`
	Currency string `json:"currency"`
	ProductCode string `json:"productCode"`
	Note string `json:"note"`
	FeeAmount float64 `json:"feeAmount"`
	Score int `json:"score"`
	ApprovedBy string `json:"approvedBy"`
	ExternalId string `json:"externalId"`
	Active bool `json:"active"`
	Amount float64 `json:"amount"`
	Attempts int `json:"attempts"`
	CreatedAt time.Time `json:"createdAt"`
	RatePercent float64 `json:"ratePercent"`
	LimitAmount float64 `json:"limitAmount"`
	Reference string `json:"reference"`
	RiskBand string `json:"riskBand"`
	EffectiveDate time.Time `json:"effectiveDate"`
	DueDate time.Time `json:"dueDate"`
	Term int `json:"term"`
	BranchCode string `json:"branchCode"`
	Channel string `json:"channel"`
	Priority int `json:"priority"`
	ReasonCode string `json:"reasonCode"`
	AccountId string `json:"accountId"`
	Status string `json:"status"`
	Region string `json:"region"`
}
