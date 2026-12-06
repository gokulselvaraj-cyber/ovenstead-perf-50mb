export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Claim {
  id: string;
  status: string;
  accountId: string;
  channel?: string;
  createdAt: string;
  priority: number;
  productCode?: string;
  customerId: string;
  branchCode: string;
  region?: string;
  approvedBy: string;
  dueDate: string;
  reasonCode?: string;
  note: string;
  riskBand: string;
  ratePercent?: number;
  amount: number;
  currency: string;
  score?: number;
  effectiveDate: string;
  attempts: number;
  term?: number;
  feeAmount: number;
  externalId: string;
  active?: boolean;
  reference: string;
  limitAmount: number;
  expiryDate?: string;
  updatedAt: string;
}
