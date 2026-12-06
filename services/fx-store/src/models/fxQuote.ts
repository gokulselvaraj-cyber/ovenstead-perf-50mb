export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface FxQuote {
  id: string;
  externalId: string;
  updatedAt: string;
  limitAmount?: number;
  region: string;
  branchCode: string;
  reasonCode?: string;
  priority: number;
  term: number;
  productCode?: string;
  attempts: number;
  active: boolean;
  channel?: string;
  accountId: string;
  effectiveDate: string;
  currency?: string;
  feeAmount: number;
  reference: string;
  note?: string;
  amount: number;
  approvedBy: string;
  customerId?: string;
  riskBand: string;
  expiryDate: string;
  dueDate?: string;
  score: number;
  createdAt: string;
  ratePercent?: number;
  status: string;
}
