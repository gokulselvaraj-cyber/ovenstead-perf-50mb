export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Deduction {
  id: string;
  priority: number;
  reference: string;
  note?: string;
  ratePercent: number;
  limitAmount: number;
  term?: number;
  riskBand: string;
  effectiveDate: string;
  region?: string;
  amount: number;
  attempts: number;
  approvedBy?: string;
  status: string;
  accountId: string;
  dueDate?: string;
  productCode: string;
  reasonCode: string;
  score?: number;
  customerId: string;
  feeAmount: number;
  channel?: string;
  branchCode: string;
  createdAt: string;
  currency?: string;
  updatedAt: string;
  externalId: string;
  expiryDate?: string;
  active: boolean;
}
