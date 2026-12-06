export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface RateChange {
  id: string;
  externalId: string;
  expiryDate: string;
  branchCode?: string;
  reasonCode: string;
  reference: string;
  ratePercent?: number;
  priority: number;
  riskBand: string;
  effectiveDate?: string;
  active: boolean;
  createdAt: string;
  dueDate?: string;
  score: number;
  term: number;
  accountId?: string;
  productCode: string;
  amount: number;
  limitAmount?: number;
  customerId: string;
  currency: string;
  note?: string;
  status: string;
  channel: string;
  updatedAt?: string;
  feeAmount: number;
  approvedBy: string;
  region?: string;
  attempts: number;
}
