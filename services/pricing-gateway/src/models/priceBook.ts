export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface PriceBook {
  id: string;
  updatedAt: string;
  reasonCode: string;
  currency?: string;
  priority: number;
  score: number;
  reference?: string;
  region: string;
  ratePercent: number;
  customerId?: string;
  status: string;
  approvedBy: string;
  note?: string;
  expiryDate: string;
  limitAmount: number;
  attempts?: number;
  active: boolean;
  branchCode: string;
  createdAt?: string;
  channel: string;
  term: number;
  productCode?: string;
  feeAmount: number;
  amount: number;
  dueDate?: string;
  externalId: string;
  riskBand: string;
  effectiveDate?: string;
  accountId: string;
}
