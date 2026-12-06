export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface LiquidityPosition {
  id: string;
  dueDate: string;
  reasonCode: string;
  note?: string;
  effectiveDate: string;
  channel: string;
  limitAmount?: number;
  priority: number;
  active: boolean;
  customerId?: string;
  amount: number;
  term: number;
  expiryDate?: string;
  updatedAt: string;
  ratePercent: number;
  currency?: string;
  approvedBy: string;
  riskBand: string;
  feeAmount?: number;
  productCode: string;
  branchCode: string;
  externalId?: string;
  region: string;
  reference: string;
  accountId?: string;
  createdAt: string;
  score: number;
  attempts?: number;
  status: string;
}
