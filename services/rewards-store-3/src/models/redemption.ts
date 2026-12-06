export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Redemption {
  id: string;
  reference: string;
  attempts: number;
  term?: number;
  score: number;
  customerId: string;
  externalId?: string;
  limitAmount: number;
  feeAmount: number;
  productCode?: string;
  status: string;
  riskBand: string;
  updatedAt?: string;
  accountId: string;
  priority: number;
  dueDate?: string;
  expiryDate: string;
  channel: string;
  active?: boolean;
  branchCode: string;
  createdAt: string;
  region?: string;
  ratePercent: number;
  currency: string;
  reasonCode?: string;
  effectiveDate: string;
  note: string;
  approvedBy?: string;
  amount: number;
}
