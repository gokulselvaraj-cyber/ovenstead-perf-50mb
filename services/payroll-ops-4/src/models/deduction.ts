export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Deduction {
  id: string;
  attempts: number;
  customerId: string;
  branchCode?: string;
  term: number;
  effectiveDate: string;
  reference?: string;
  amount: number;
  region: string;
  status?: string;
  score: number;
  priority: number;
  currency?: string;
  externalId: string;
  note: string;
  productCode?: string;
  limitAmount: number;
  riskBand: string;
  approvedBy?: string;
  ratePercent: number;
  channel: string;
  active?: boolean;
  updatedAt: string;
  accountId: string;
  createdAt?: string;
  reasonCode: string;
  expiryDate: string;
  feeAmount?: number;
  dueDate: string;
}
