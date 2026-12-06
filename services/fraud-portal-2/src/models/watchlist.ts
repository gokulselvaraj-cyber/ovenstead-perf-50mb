export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Watchlist {
  id: string;
  customerId: string;
  attempts: number;
  region?: string;
  active: boolean;
  riskBand: string;
  note?: string;
  effectiveDate: string;
  amount: number;
  approvedBy?: string;
  status: string;
  updatedAt: string;
  reference?: string;
  ratePercent: number;
  priority: number;
  expiryDate?: string;
  reasonCode: string;
  channel: string;
  limitAmount?: number;
  createdAt: string;
  score: number;
  term?: number;
  accountId: string;
  productCode: string;
  dueDate?: string;
  branchCode: string;
  externalId: string;
  feeAmount?: number;
  currency: string;
}
