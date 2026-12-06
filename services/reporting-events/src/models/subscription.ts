export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Subscription {
  id: string;
  currency: string;
  feeAmount: number;
  score?: number;
  dueDate: string;
  updatedAt: string;
  amount?: number;
  expiryDate: string;
  riskBand: string;
  branchCode?: string;
  accountId: string;
  ratePercent: number;
  region?: string;
  status: string;
  active: boolean;
  channel?: string;
  priority: number;
  limitAmount: number;
  effectiveDate?: string;
  approvedBy: string;
  note: string;
  term?: number;
  productCode: string;
  attempts: number;
  externalId?: string;
  customerId: string;
  createdAt: string;
  reference?: string;
  reasonCode: string;
}
