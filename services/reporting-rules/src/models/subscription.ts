export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Subscription {
  id: string;
  channel: string;
  dueDate: string;
  accountId?: string;
  updatedAt: string;
  region: string;
  externalId?: string;
  reference: string;
  riskBand: string;
  effectiveDate?: string;
  status: string;
  note: string;
  feeAmount?: number;
  ratePercent: number;
  expiryDate: string;
  score?: number;
  currency: string;
  createdAt: string;
  branchCode?: string;
  customerId: string;
  approvedBy: string;
  attempts?: number;
  amount: number;
  priority: number;
  term?: number;
  productCode: string;
  reasonCode: string;
  limitAmount?: number;
  active: boolean;
}
