export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Watchlist {
  id: string;
  status: string;
  expiryDate: string;
  externalId?: string;
  feeAmount: number;
  accountId: string;
  approvedBy?: string;
  limitAmount: number;
  branchCode: string;
  reference?: string;
  productCode: string;
  ratePercent: number;
  updatedAt?: string;
  active: boolean;
  region: string;
  channel?: string;
  reasonCode: string;
  createdAt: string;
  attempts?: number;
  currency: string;
  amount: number;
  priority?: number;
  customerId: string;
  note: string;
  term?: number;
  score: number;
  effectiveDate: string;
  riskBand?: string;
  dueDate: string;
}
