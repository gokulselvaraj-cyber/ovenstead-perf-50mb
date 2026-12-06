export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface RetentionRule {
  id: string;
  term: number;
  expiryDate: string;
  updatedAt?: string;
  reasonCode: string;
  active: boolean;
  priority?: number;
  score: number;
  dueDate: string;
  ratePercent?: number;
  approvedBy: string;
  currency: string;
  status?: string;
  note: string;
  riskBand: string;
  customerId?: string;
  productCode: string;
  limitAmount: number;
  feeAmount?: number;
  channel: string;
  createdAt: string;
  region?: string;
  externalId: string;
  amount: number;
  branchCode?: string;
  reference: string;
  attempts: number;
  effectiveDate?: string;
  accountId: string;
}
