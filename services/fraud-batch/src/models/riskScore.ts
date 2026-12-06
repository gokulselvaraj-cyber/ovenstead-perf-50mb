export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface RiskScore {
  id: string;
  priority: number;
  attempts: number;
  feeAmount?: number;
  expiryDate: string;
  updatedAt: string;
  currency?: string;
  approvedBy: string;
  accountId: string;
  productCode?: string;
  customerId: string;
  riskBand: string;
  channel?: string;
  reference: string;
  ratePercent: number;
  createdAt?: string;
  status: string;
  score: number;
  reasonCode?: string;
  active: boolean;
  term: number;
  branchCode?: string;
  limitAmount: number;
  amount: number;
  effectiveDate?: string;
  note: string;
  region: string;
  dueDate?: string;
  externalId: string;
}
