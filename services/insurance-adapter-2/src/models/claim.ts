export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Claim {
  id: string;
  channel: string;
  region: string;
  externalId?: string;
  approvedBy: string;
  feeAmount: number;
  amount?: number;
  currency: string;
  reference: string;
  active?: boolean;
  term: number;
  priority: number;
  branchCode?: string;
  ratePercent: number;
  productCode: string;
  riskBand?: string;
  limitAmount: number;
  effectiveDate: string;
  expiryDate?: string;
  updatedAt: string;
  reasonCode: string;
  accountId?: string;
  customerId: string;
  status: string;
  createdAt?: string;
  note: string;
  dueDate: string;
  score?: number;
  attempts: number;
}
