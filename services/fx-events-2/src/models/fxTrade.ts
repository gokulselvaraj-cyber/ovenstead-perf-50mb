export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface FxTrade {
  id: string;
  createdAt: string;
  channel: string;
  reasonCode?: string;
  term: number;
  ratePercent: number;
  riskBand?: string;
  note: string;
  attempts: number;
  status?: string;
  feeAmount: number;
  score: number;
  updatedAt?: string;
  productCode: string;
  effectiveDate: string;
  priority?: number;
  externalId: string;
  currency: string;
  region?: string;
  amount: number;
  expiryDate: string;
  dueDate?: string;
  reference: string;
  customerId: string;
  limitAmount?: number;
  accountId: string;
  approvedBy: string;
  active?: boolean;
  branchCode: string;
}
