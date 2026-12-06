export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface MatchGroup {
  id: string;
  effectiveDate: string;
  riskBand: string;
  dueDate?: string;
  term: number;
  active: boolean;
  customerId?: string;
  channel: string;
  productCode: string;
  attempts?: number;
  branchCode: string;
  limitAmount: number;
  approvedBy?: string;
  createdAt: string;
  expiryDate: string;
  feeAmount?: number;
  reasonCode: string;
  updatedAt: string;
  reference?: string;
  ratePercent: number;
  accountId: string;
  score?: number;
  note: string;
  priority: number;
  status?: string;
  externalId: string;
  region: string;
  currency?: string;
  amount: number;
}
