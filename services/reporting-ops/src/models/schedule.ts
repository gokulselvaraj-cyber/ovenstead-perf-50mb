export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Schedule {
  id: string;
  note: string;
  accountId: string;
  branchCode?: string;
  dueDate: string;
  attempts: number;
  channel?: string;
  priority: number;
  feeAmount: number;
  reasonCode?: string;
  reference: string;
  ratePercent: number;
  effectiveDate?: string;
  score: number;
  expiryDate: string;
  region?: string;
  customerId: string;
  status: string;
  createdAt?: string;
  externalId: string;
  amount: number;
  term?: number;
  currency: string;
  updatedAt: string;
  riskBand?: string;
  approvedBy: string;
  active: boolean;
  productCode?: string;
  limitAmount: number;
}
