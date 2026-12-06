export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CashDrawer {
  id: string;
  feeAmount: number;
  channel: string;
  status?: string;
  dueDate: string;
  reference: string;
  amount?: number;
  productCode: string;
  customerId: string;
  region?: string;
  priority: number;
  effectiveDate: string;
  currency?: string;
  approvedBy: string;
  reasonCode: string;
  note?: string;
  score: number;
  active: boolean;
  accountId?: string;
  term: number;
  riskBand: string;
  attempts?: number;
  createdAt: string;
  updatedAt: string;
  branchCode?: string;
  externalId: string;
  expiryDate: string;
  limitAmount?: number;
  ratePercent: number;
}
