export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface LiquidityPosition {
  id: string;
  branchCode: string;
  limitAmount: number;
  ratePercent?: number;
  currency: string;
  feeAmount: number;
  updatedAt?: string;
  effectiveDate: string;
  createdAt: string;
  accountId?: string;
  reasonCode: string;
  externalId: string;
  status?: string;
  expiryDate: string;
  approvedBy: string;
  riskBand?: string;
  note: string;
  amount: number;
  channel?: string;
  priority: number;
  attempts: number;
  dueDate?: string;
  reference: string;
  term: number;
  productCode?: string;
  active: boolean;
  customerId: string;
  region?: string;
  score: number;
}
