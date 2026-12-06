export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CashDrawer {
  id: string;
  ratePercent: number;
  approvedBy: string;
  priority?: number;
  amount: number;
  reasonCode: string;
  expiryDate?: string;
  region: string;
  limitAmount: number;
  reference?: string;
  productCode: string;
  score: number;
  customerId?: string;
  riskBand: string;
  createdAt: string;
  effectiveDate?: string;
  note: string;
  branchCode: string;
  channel?: string;
  currency: string;
  status: string;
  dueDate?: string;
  updatedAt: string;
  attempts: number;
  feeAmount?: number;
  active: boolean;
  term: number;
  externalId?: string;
  accountId: string;
}
