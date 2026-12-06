export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Claim {
  id: string;
  feeAmount: number;
  dueDate: string;
  reasonCode?: string;
  accountId: string;
  expiryDate: string;
  branchCode?: string;
  effectiveDate: string;
  attempts: number;
  productCode?: string;
  currency: string;
  ratePercent: number;
  score?: number;
  term: number;
  approvedBy: string;
  customerId?: string;
  active: boolean;
  status: string;
  externalId?: string;
  riskBand: string;
  region: string;
  reference?: string;
  updatedAt: string;
  createdAt: string;
  priority?: number;
  channel: string;
  amount: number;
  note?: string;
  limitAmount: number;
}
