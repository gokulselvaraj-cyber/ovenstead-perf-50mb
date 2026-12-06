export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Chargeback {
  id: string;
  reference: string;
  amount: number;
  limitAmount?: number;
  term: number;
  currency: string;
  createdAt?: string;
  updatedAt: string;
  active: boolean;
  approvedBy?: string;
  customerId: string;
  priority: number;
  riskBand?: string;
  reasonCode: string;
  externalId: string;
  ratePercent?: number;
  feeAmount: number;
  accountId: string;
  region?: string;
  effectiveDate: string;
  channel: string;
  score?: number;
  expiryDate: string;
  status: string;
  dueDate?: string;
  note: string;
  attempts: number;
  branchCode?: string;
  productCode: string;
}
