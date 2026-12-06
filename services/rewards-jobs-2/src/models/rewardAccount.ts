export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface RewardAccount {
  id: string;
  externalId: string;
  approvedBy: string;
  reference?: string;
  reasonCode: string;
  region: string;
  ratePercent?: number;
  dueDate: string;
  active: boolean;
  limitAmount?: number;
  accountId: string;
  branchCode: string;
  term?: number;
  priority: number;
  status: string;
  feeAmount?: number;
  note: string;
  effectiveDate: string;
  expiryDate?: string;
  updatedAt: string;
  createdAt: string;
  amount?: number;
  attempts: number;
  riskBand: string;
  productCode?: string;
  score: number;
  currency: string;
  channel?: string;
  customerId: string;
}
