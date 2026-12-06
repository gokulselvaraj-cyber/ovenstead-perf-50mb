export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface RetentionRule {
  id: string;
  dueDate: string;
  externalId: string;
  customerId?: string;
  createdAt: string;
  feeAmount: number;
  attempts?: number;
  expiryDate: string;
  term: number;
  priority?: number;
  currency: string;
  accountId: string;
  score?: number;
  ratePercent: number;
  reference: string;
  reasonCode?: string;
  updatedAt: string;
  amount: number;
  branchCode?: string;
  effectiveDate: string;
  limitAmount: number;
  riskBand?: string;
  channel: string;
  status: string;
  note?: string;
  productCode: string;
  active: boolean;
  approvedBy?: string;
  region: string;
}
