export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Discount {
  id: string;
  approvedBy: string;
  note: string;
  feeAmount?: number;
  branchCode: string;
  customerId: string;
  reference?: string;
  externalId: string;
  term: number;
  region?: string;
  ratePercent: number;
  updatedAt: string;
  active?: boolean;
  channel: string;
  accountId: string;
  reasonCode?: string;
  priority: number;
  dueDate: string;
  createdAt?: string;
  attempts: number;
  currency: string;
  riskBand?: string;
  status: string;
  expiryDate: string;
  productCode?: string;
  limitAmount: number;
  effectiveDate: string;
  amount?: number;
  score: number;
}
