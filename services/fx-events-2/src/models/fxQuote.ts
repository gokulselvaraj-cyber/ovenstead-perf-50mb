export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface FxQuote {
  id: string;
  channel: string;
  customerId: string;
  term?: number;
  effectiveDate: string;
  expiryDate: string;
  currency?: string;
  approvedBy: string;
  feeAmount: number;
  reference?: string;
  riskBand: string;
  ratePercent: number;
  branchCode?: string;
  region: string;
  status: string;
  priority?: number;
  reasonCode: string;
  accountId: string;
  score?: number;
  updatedAt: string;
  amount: number;
  createdAt?: string;
  attempts: number;
  dueDate: string;
  active?: boolean;
  limitAmount: number;
  productCode: string;
  externalId?: string;
  note: string;
}
