export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Withdrawal {
  id: string;
  dueDate: string;
  channel: string;
  note?: string;
  reasonCode: string;
  currency: string;
  active?: boolean;
  attempts: number;
  effectiveDate: string;
  reference?: string;
  externalId: string;
  limitAmount: number;
  expiryDate?: string;
  term: number;
  amount: number;
  productCode?: string;
  updatedAt: string;
  ratePercent: number;
  status?: string;
  feeAmount: number;
  customerId: string;
  region?: string;
  riskBand: string;
  priority: number;
  createdAt?: string;
  branchCode: string;
  approvedBy: string;
  score?: number;
  accountId: string;
}
