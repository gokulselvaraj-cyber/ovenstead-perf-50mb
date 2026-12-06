export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface RetentionRule {
  id: string;
  region: string;
  status: string;
  attempts?: number;
  externalId: string;
  amount: number;
  productCode?: string;
  limitAmount: number;
  branchCode: string;
  approvedBy?: string;
  priority: number;
  reference: string;
  score?: number;
  updatedAt: string;
  term: number;
  createdAt?: string;
  active: boolean;
  dueDate: string;
  reasonCode?: string;
  riskBand: string;
  accountId: string;
  feeAmount?: number;
  note: string;
  effectiveDate: string;
  currency?: string;
  ratePercent: number;
  expiryDate: string;
  customerId?: string;
  channel: string;
}
