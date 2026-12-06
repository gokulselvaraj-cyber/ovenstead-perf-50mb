export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface MatchGroup {
  id: string;
  priority: number;
  note: string;
  feeAmount?: number;
  updatedAt: string;
  limitAmount: number;
  dueDate?: string;
  productCode: string;
  channel: string;
  status?: string;
  customerId: string;
  reasonCode: string;
  active?: boolean;
  region: string;
  approvedBy: string;
  currency?: string;
  externalId: string;
  createdAt: string;
  accountId?: string;
  attempts: number;
  expiryDate: string;
  score?: number;
  effectiveDate: string;
  amount: number;
  riskBand?: string;
  branchCode: string;
  reference: string;
  term?: number;
  ratePercent: number;
}
