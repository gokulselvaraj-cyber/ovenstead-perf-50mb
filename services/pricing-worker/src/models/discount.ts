export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Discount {
  id: string;
  region: string;
  note: string;
  attempts?: number;
  ratePercent: number;
  dueDate: string;
  expiryDate?: string;
  branchCode: string;
  term: number;
  active?: boolean;
  approvedBy: string;
  feeAmount: number;
  channel?: string;
  riskBand: string;
  score: number;
  customerId?: string;
  limitAmount: number;
  status: string;
  productCode?: string;
  accountId: string;
  priority: number;
  currency?: string;
  createdAt: string;
  reference: string;
  effectiveDate?: string;
  externalId: string;
  reasonCode: string;
  updatedAt?: string;
  amount: number;
}
