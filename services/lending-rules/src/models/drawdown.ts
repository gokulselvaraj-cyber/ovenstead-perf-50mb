export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Drawdown {
  id: string;
  riskBand: string;
  note: string;
  createdAt?: string;
  limitAmount: number;
  accountId: string;
  approvedBy?: string;
  score: number;
  feeAmount: number;
  ratePercent?: number;
  productCode: string;
  dueDate: string;
  customerId?: string;
  active: boolean;
  updatedAt: string;
  channel?: string;
  attempts: number;
  externalId: string;
  amount?: number;
  term: number;
  reference: string;
  expiryDate?: string;
  region: string;
  branchCode: string;
  status?: string;
  currency: string;
  effectiveDate: string;
  reasonCode?: string;
  priority: number;
}
