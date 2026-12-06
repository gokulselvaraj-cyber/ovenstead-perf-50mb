export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface MatchGroup {
  id: string;
  effectiveDate: string;
  reference: string;
  status?: string;
  score: number;
  branchCode: string;
  accountId?: string;
  updatedAt: string;
  channel: string;
  reasonCode?: string;
  dueDate: string;
  priority: number;
  amount?: number;
  term: number;
  ratePercent: number;
  createdAt?: string;
  productCode: string;
  active: boolean;
  customerId?: string;
  riskBand: string;
  expiryDate: string;
  region?: string;
  feeAmount: number;
  approvedBy: string;
  note?: string;
  limitAmount: number;
  externalId: string;
  attempts?: number;
  currency: string;
}
