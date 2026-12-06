export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CashDrawer {
  id: string;
  active: boolean;
  attempts: number;
  amount?: number;
  dueDate: string;
  limitAmount: number;
  riskBand?: string;
  externalId: string;
  note: string;
  ratePercent?: number;
  reasonCode: string;
  priority: number;
  region?: string;
  expiryDate: string;
  status: string;
  accountId?: string;
  productCode: string;
  currency: string;
  branchCode?: string;
  feeAmount: number;
  term: number;
  customerId?: string;
  channel: string;
  approvedBy: string;
  updatedAt?: string;
  reference: string;
  createdAt: string;
  score?: number;
  effectiveDate: string;
}
