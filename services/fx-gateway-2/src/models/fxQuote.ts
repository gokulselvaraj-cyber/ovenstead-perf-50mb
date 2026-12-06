export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface FxQuote {
  id: string;
  branchCode: string;
  attempts: number;
  ratePercent?: number;
  riskBand: string;
  amount: number;
  approvedBy?: string;
  note: string;
  priority: number;
  region?: string;
  externalId: string;
  score: number;
  reasonCode?: string;
  reference: string;
  effectiveDate: string;
  accountId?: string;
  status: string;
  dueDate: string;
  productCode?: string;
  expiryDate: string;
  createdAt: string;
  feeAmount?: number;
  channel: string;
  term: number;
  currency?: string;
  customerId: string;
  updatedAt: string;
  active?: boolean;
  limitAmount: number;
}
