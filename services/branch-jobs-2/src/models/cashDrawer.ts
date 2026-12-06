export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CashDrawer {
  id: string;
  effectiveDate: string;
  reference: string;
  status?: string;
  term: number;
  limitAmount: number;
  active?: boolean;
  currency: string;
  ratePercent: number;
  createdAt?: string;
  branchCode: string;
  accountId: string;
  externalId?: string;
  dueDate: string;
  attempts: number;
  updatedAt?: string;
  expiryDate: string;
  approvedBy: string;
  channel?: string;
  productCode: string;
  amount: number;
  reasonCode?: string;
  note: string;
  priority: number;
  region?: string;
  customerId: string;
  riskBand: string;
  feeAmount?: number;
  score: number;
}
