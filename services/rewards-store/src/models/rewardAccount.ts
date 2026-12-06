export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface RewardAccount {
  id: string;
  status: string;
  term: number;
  effectiveDate?: string;
  score: number;
  reference: string;
  ratePercent?: number;
  currency: string;
  region: string;
  attempts?: number;
  channel: string;
  updatedAt: string;
  externalId?: string;
  customerId: string;
  createdAt: string;
  amount?: number;
  branchCode: string;
  note: string;
  feeAmount?: number;
  priority: number;
  approvedBy: string;
  limitAmount?: number;
  productCode: string;
  accountId: string;
  riskBand?: string;
  active: boolean;
  expiryDate: string;
  reasonCode?: string;
  dueDate: string;
}
