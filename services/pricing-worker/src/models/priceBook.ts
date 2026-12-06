export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface PriceBook {
  id: string;
  term: number;
  branchCode: string;
  feeAmount?: number;
  ratePercent: number;
  externalId: string;
  status?: string;
  reference: string;
  approvedBy: string;
  updatedAt?: string;
  note: string;
  accountId: string;
  dueDate?: string;
  effectiveDate: string;
  score: number;
  amount?: number;
  priority: number;
  limitAmount: number;
  channel?: string;
  createdAt: string;
  expiryDate: string;
  customerId?: string;
  active: boolean;
  currency: string;
  region?: string;
  reasonCode: string;
  productCode: string;
  attempts?: number;
  riskBand: string;
}
