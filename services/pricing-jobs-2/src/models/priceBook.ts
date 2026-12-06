export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface PriceBook {
  id: string;
  limitAmount: number;
  updatedAt: string;
  region?: string;
  createdAt: string;
  productCode: string;
  dueDate?: string;
  reasonCode: string;
  term: number;
  riskBand?: string;
  amount: number;
  currency: string;
  channel?: string;
  priority: number;
  ratePercent: number;
  customerId?: string;
  status: string;
  approvedBy: string;
  branchCode?: string;
  reference: string;
  attempts: number;
  note?: string;
  externalId: string;
  accountId: string;
  effectiveDate?: string;
  score: number;
  expiryDate: string;
  feeAmount?: number;
  active: boolean;
}
