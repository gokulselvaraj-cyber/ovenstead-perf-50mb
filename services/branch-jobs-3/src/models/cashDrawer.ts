export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CashDrawer {
  id: string;
  active: boolean;
  accountId: string;
  updatedAt?: string;
  riskBand: string;
  externalId: string;
  amount?: number;
  channel: string;
  currency: string;
  ratePercent?: number;
  expiryDate: string;
  createdAt: string;
  branchCode?: string;
  score: number;
  priority: number;
  effectiveDate?: string;
  dueDate: string;
  reasonCode: string;
  approvedBy?: string;
  limitAmount: number;
  customerId: string;
  term?: number;
  attempts: number;
  status: string;
  note?: string;
  region: string;
  productCode: string;
  feeAmount?: number;
  reference: string;
}
