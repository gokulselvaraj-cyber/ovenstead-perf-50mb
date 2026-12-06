export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface MatchGroup {
  id: string;
  dueDate: string;
  feeAmount: number;
  reasonCode?: string;
  effectiveDate: string;
  externalId: string;
  productCode?: string;
  active: boolean;
  branchCode: string;
  updatedAt?: string;
  priority: number;
  limitAmount: number;
  score?: number;
  attempts: number;
  channel: string;
  status?: string;
  riskBand: string;
  region: string;
  accountId?: string;
  ratePercent: number;
  note: string;
  term?: number;
  currency: string;
  approvedBy: string;
  customerId?: string;
  createdAt: string;
  reference: string;
  expiryDate?: string;
  amount: number;
}
