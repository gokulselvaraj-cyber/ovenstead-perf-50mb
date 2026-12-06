export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface FxQuote {
  id: string;
  dueDate: string;
  note: string;
  currency?: string;
  status: string;
  ratePercent: number;
  externalId?: string;
  reference: string;
  limitAmount: number;
  amount?: number;
  approvedBy: string;
  score: number;
  active?: boolean;
  accountId: string;
  channel: string;
  attempts?: number;
  updatedAt: string;
  region: string;
  customerId?: string;
  productCode: string;
  createdAt: string;
  branchCode?: string;
  expiryDate: string;
  term: number;
  priority?: number;
  feeAmount: number;
  effectiveDate: string;
  riskBand?: string;
  reasonCode: string;
}
