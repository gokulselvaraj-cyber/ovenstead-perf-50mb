export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CashDrawer {
  id: string;
  effectiveDate: string;
  term: number;
  status?: string;
  riskBand: string;
  feeAmount: number;
  priority?: number;
  region: string;
  productCode: string;
  ratePercent?: number;
  approvedBy: string;
  channel: string;
  dueDate?: string;
  expiryDate: string;
  updatedAt: string;
  branchCode?: string;
  createdAt: string;
  reasonCode: string;
  score?: number;
  reference: string;
  amount: number;
  active?: boolean;
  attempts: number;
  limitAmount: number;
  customerId?: string;
  note: string;
  externalId: string;
  currency?: string;
  accountId: string;
}
