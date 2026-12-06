export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Watchlist {
  id: string;
  region: string;
  term: number;
  ratePercent?: number;
  feeAmount: number;
  customerId: string;
  reference?: string;
  effectiveDate: string;
  updatedAt: string;
  dueDate?: string;
  active: boolean;
  branchCode: string;
  score?: number;
  productCode: string;
  accountId: string;
  status?: string;
  reasonCode: string;
  note: string;
  channel?: string;
  currency: string;
  expiryDate: string;
  attempts?: number;
  externalId: string;
  createdAt: string;
  limitAmount?: number;
  approvedBy: string;
  riskBand: string;
  priority?: number;
  amount: number;
}
