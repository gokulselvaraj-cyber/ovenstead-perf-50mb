export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Watchlist {
  id: string;
  active: boolean;
  attempts: number;
  channel?: string;
  expiryDate: string;
  status: string;
  limitAmount?: number;
  dueDate: string;
  approvedBy: string;
  score?: number;
  priority: number;
  note: string;
  createdAt?: string;
  currency: string;
  updatedAt: string;
  reference?: string;
  branchCode: string;
  ratePercent: number;
  productCode?: string;
  region: string;
  effectiveDate: string;
  externalId?: string;
  feeAmount: number;
  customerId: string;
  amount?: number;
  accountId: string;
  riskBand: string;
  term?: number;
  reasonCode: string;
}
