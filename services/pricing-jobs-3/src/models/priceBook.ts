export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface PriceBook {
  id: string;
  term: number;
  limitAmount: number;
  expiryDate?: string;
  createdAt: string;
  dueDate: string;
  note?: string;
  branchCode: string;
  currency: string;
  active?: boolean;
  attempts: number;
  reasonCode: string;
  region?: string;
  score: number;
  channel: string;
  effectiveDate?: string;
  priority: number;
  externalId: string;
  ratePercent?: number;
  updatedAt: string;
  accountId: string;
  feeAmount?: number;
  status: string;
  productCode: string;
  amount?: number;
  approvedBy: string;
  riskBand: string;
  customerId?: string;
  reference: string;
}
