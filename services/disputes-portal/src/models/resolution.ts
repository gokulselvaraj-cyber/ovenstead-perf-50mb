export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Resolution {
  id: string;
  status: string;
  reasonCode: string;
  note?: string;
  externalId: string;
  reference: string;
  channel?: string;
  limitAmount: number;
  term: number;
  approvedBy?: string;
  expiryDate: string;
  attempts: number;
  branchCode?: string;
  currency: string;
  riskBand: string;
  createdAt?: string;
  amount: number;
  productCode: string;
  effectiveDate?: string;
  score: number;
  customerId: string;
  region?: string;
  feeAmount: number;
  updatedAt: string;
  ratePercent?: number;
  active: boolean;
  accountId: string;
  dueDate?: string;
  priority: number;
}
