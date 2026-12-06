export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Discount {
  id: string;
  priority: number;
  externalId: string;
  createdAt?: string;
  note: string;
  reference: string;
  amount?: number;
  productCode: string;
  riskBand: string;
  feeAmount?: number;
  term: number;
  status: string;
  ratePercent?: number;
  expiryDate: string;
  dueDate: string;
  approvedBy?: string;
  currency: string;
  branchCode: string;
  accountId?: string;
  region: string;
  updatedAt: string;
  customerId?: string;
  limitAmount: number;
  reasonCode: string;
  channel?: string;
  attempts: number;
  active: boolean;
  effectiveDate?: string;
  score: number;
}
