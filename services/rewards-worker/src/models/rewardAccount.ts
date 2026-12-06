export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface RewardAccount {
  id: string;
  ratePercent: number;
  term: number;
  approvedBy?: string;
  limitAmount: number;
  channel: string;
  dueDate?: string;
  customerId: string;
  riskBand: string;
  effectiveDate?: string;
  active: boolean;
  updatedAt: string;
  branchCode?: string;
  score: number;
  productCode: string;
  priority?: number;
  status: string;
  reasonCode: string;
  externalId?: string;
  currency: string;
  attempts: number;
  region?: string;
  reference: string;
  createdAt: string;
  note?: string;
  accountId: string;
  amount: number;
  feeAmount?: number;
  expiryDate: string;
}
