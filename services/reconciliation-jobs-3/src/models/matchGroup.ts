export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface MatchGroup {
  id: string;
  dueDate: string;
  externalId: string;
  note?: string;
  branchCode: string;
  customerId: string;
  amount?: number;
  priority: number;
  limitAmount: number;
  expiryDate?: string;
  riskBand: string;
  productCode: string;
  active?: boolean;
  currency: string;
  reasonCode: string;
  ratePercent?: number;
  attempts: number;
  reference: string;
  channel?: string;
  createdAt: string;
  feeAmount: number;
  approvedBy?: string;
  status: string;
  effectiveDate: string;
  updatedAt?: string;
  region: string;
  term: number;
  score?: number;
  accountId: string;
}
