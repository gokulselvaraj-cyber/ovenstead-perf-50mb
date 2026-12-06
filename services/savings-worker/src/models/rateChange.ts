export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface RateChange {
  id: string;
  approvedBy: string;
  branchCode: string;
  attempts?: number;
  ratePercent: number;
  updatedAt: string;
  expiryDate?: string;
  createdAt: string;
  accountId: string;
  dueDate?: string;
  reference: string;
  status: string;
  limitAmount?: number;
  riskBand: string;
  score: number;
  customerId?: string;
  productCode: string;
  reasonCode: string;
  active?: boolean;
  effectiveDate: string;
  externalId: string;
  currency?: string;
  feeAmount: number;
  amount: number;
  region?: string;
  note: string;
  term: number;
  channel?: string;
  priority: number;
}
