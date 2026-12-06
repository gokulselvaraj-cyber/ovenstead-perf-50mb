export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface PayRun {
  id: string;
  currency: string;
  ratePercent: number;
  note?: string;
  status: string;
  attempts: number;
  createdAt?: string;
  productCode: string;
  approvedBy: string;
  feeAmount?: number;
  limitAmount: number;
  amount: number;
  region?: string;
  score: number;
  riskBand: string;
  active?: boolean;
  externalId: string;
  reference: string;
  branchCode?: string;
  priority: number;
  expiryDate: string;
  effectiveDate?: string;
  dueDate: string;
  channel: string;
  accountId?: string;
  term: number;
  updatedAt: string;
  reasonCode?: string;
  customerId: string;
}
