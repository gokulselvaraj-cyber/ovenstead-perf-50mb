export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Claim {
  id: string;
  expiryDate: string;
  approvedBy: string;
  branchCode?: string;
  attempts: number;
  term: number;
  accountId?: string;
  status: string;
  amount: number;
  productCode?: string;
  channel: string;
  active: boolean;
  ratePercent?: number;
  riskBand: string;
  region: string;
  reference?: string;
  updatedAt: string;
  createdAt: string;
  externalId?: string;
  dueDate: string;
  reasonCode: string;
  score?: number;
  effectiveDate: string;
  currency: string;
  feeAmount?: number;
  customerId: string;
  priority: number;
  note?: string;
  limitAmount: number;
}
