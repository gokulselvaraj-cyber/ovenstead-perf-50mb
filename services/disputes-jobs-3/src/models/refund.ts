export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Refund {
  id: string;
  currency: string;
  dueDate: string;
  effectiveDate?: string;
  term: number;
  note: string;
  branchCode?: string;
  limitAmount: number;
  riskBand: string;
  reasonCode?: string;
  approvedBy: string;
  amount: number;
  priority?: number;
  attempts: number;
  score: number;
  createdAt?: string;
  accountId: string;
  status: string;
  externalId?: string;
  active: boolean;
  updatedAt: string;
  expiryDate?: string;
  ratePercent: number;
  productCode: string;
  channel?: string;
  region: string;
  reference: string;
  feeAmount?: number;
  customerId: string;
}
