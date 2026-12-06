export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CreditDecision {
  id: string;
  status: string;
  dueDate: string;
  priority?: number;
  reference: string;
  feeAmount: number;
  productCode?: string;
  currency: string;
  region: string;
  amount?: number;
  reasonCode: string;
  customerId: string;
  createdAt?: string;
  active: boolean;
  channel: string;
  expiryDate?: string;
  branchCode: string;
  externalId: string;
  ratePercent?: number;
  updatedAt: string;
  riskBand: string;
  note?: string;
  effectiveDate: string;
  score: number;
  attempts?: number;
  accountId: string;
  limitAmount: number;
  term?: number;
  approvedBy: string;
}
