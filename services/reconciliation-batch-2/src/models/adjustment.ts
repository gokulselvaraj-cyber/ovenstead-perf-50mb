export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Adjustment {
  id: string;
  channel: string;
  customerId: string;
  limitAmount?: number;
  reference: string;
  riskBand: string;
  createdAt?: string;
  branchCode: string;
  approvedBy: string;
  reasonCode?: string;
  accountId: string;
  term: number;
  active?: boolean;
  note: string;
  ratePercent: number;
  attempts?: number;
  priority: number;
  expiryDate: string;
  status?: string;
  dueDate: string;
  currency: string;
  updatedAt?: string;
  feeAmount: number;
  amount: number;
  effectiveDate?: string;
  productCode: string;
  score: number;
  region?: string;
  externalId: string;
}
