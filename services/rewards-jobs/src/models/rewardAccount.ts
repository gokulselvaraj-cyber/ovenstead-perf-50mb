export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface RewardAccount {
  id: string;
  createdAt: string;
  feeAmount: number;
  active?: boolean;
  attempts: number;
  effectiveDate: string;
  dueDate?: string;
  limitAmount: number;
  riskBand: string;
  reference?: string;
  reasonCode: string;
  accountId: string;
  priority?: number;
  expiryDate: string;
  note: string;
  customerId?: string;
  externalId: string;
  branchCode: string;
  channel?: string;
  term: number;
  currency: string;
  region?: string;
  updatedAt: string;
  status: string;
  score?: number;
  approvedBy: string;
  ratePercent: number;
  productCode?: string;
  amount: number;
}
