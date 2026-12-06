export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Deduction {
  id: string;
  branchCode: string;
  currency: string;
  limitAmount?: number;
  createdAt: string;
  active: boolean;
  region?: string;
  effectiveDate: string;
  status: string;
  term?: number;
  customerId: string;
  externalId: string;
  updatedAt?: string;
  score: number;
  productCode: string;
  expiryDate?: string;
  dueDate: string;
  ratePercent: number;
  reference?: string;
  riskBand: string;
  reasonCode: string;
  accountId?: string;
  feeAmount: number;
  note: string;
  approvedBy?: string;
  attempts: number;
  channel: string;
  amount?: number;
  priority: number;
}
