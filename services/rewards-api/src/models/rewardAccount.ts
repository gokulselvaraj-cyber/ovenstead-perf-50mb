export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface RewardAccount {
  id: string;
  branchCode: string;
  score: number;
  amount?: number;
  customerId: string;
  expiryDate: string;
  feeAmount?: number;
  accountId: string;
  limitAmount: number;
  reasonCode?: string;
  ratePercent: number;
  productCode: string;
  effectiveDate?: string;
  note: string;
  externalId: string;
  term?: number;
  approvedBy: string;
  status: string;
  region?: string;
  updatedAt: string;
  attempts: number;
  createdAt?: string;
  dueDate: string;
  riskBand: string;
  channel?: string;
  priority: number;
  currency: string;
  active?: boolean;
  reference: string;
}
