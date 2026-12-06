export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface LiquidityPosition {
  id: string;
  expiryDate: string;
  attempts: number;
  productCode?: string;
  currency: string;
  customerId: string;
  reasonCode?: string;
  limitAmount: number;
  updatedAt: string;
  ratePercent?: number;
  feeAmount: number;
  region: string;
  externalId?: string;
  branchCode: string;
  accountId: string;
  term?: number;
  status: string;
  amount: number;
  channel?: string;
  approvedBy: string;
  effectiveDate: string;
  reference?: string;
  dueDate: string;
  createdAt: string;
  score?: number;
  priority: number;
  riskBand: string;
  note?: string;
  active: boolean;
}
