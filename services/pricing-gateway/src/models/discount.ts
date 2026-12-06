export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Discount {
  id: string;
  status: string;
  updatedAt: string;
  currency?: string;
  active: boolean;
  note: string;
  feeAmount?: number;
  branchCode: string;
  reasonCode: string;
  effectiveDate?: string;
  riskBand: string;
  createdAt: string;
  channel?: string;
  dueDate: string;
  limitAmount: number;
  reference?: string;
  term: number;
  score: number;
  externalId?: string;
  productCode: string;
  priority: number;
  expiryDate?: string;
  approvedBy: string;
  customerId: string;
  ratePercent?: number;
  attempts: number;
  amount: number;
  accountId?: string;
  region: string;
}
