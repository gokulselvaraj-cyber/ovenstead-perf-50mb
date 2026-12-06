export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface FxTrade {
  id: string;
  active: boolean;
  limitAmount: number;
  note?: string;
  priority: number;
  createdAt: string;
  effectiveDate?: string;
  score: number;
  amount: number;
  reasonCode?: string;
  attempts: number;
  accountId: string;
  externalId?: string;
  ratePercent: number;
  customerId: string;
  channel?: string;
  productCode: string;
  feeAmount: number;
  region?: string;
  status: string;
  dueDate: string;
  updatedAt?: string;
  reference: string;
  expiryDate: string;
  term?: number;
  approvedBy: string;
  branchCode: string;
  riskBand?: string;
  currency: string;
}
