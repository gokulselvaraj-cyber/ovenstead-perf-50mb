export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface RewardAccount {
  id: string;
  productCode: string;
  createdAt: string;
  reference?: string;
  accountId: string;
  branchCode: string;
  dueDate?: string;
  effectiveDate: string;
  expiryDate: string;
  attempts?: number;
  reasonCode: string;
  currency: string;
  priority?: number;
  region: string;
  score: number;
  externalId?: string;
  customerId: string;
  ratePercent: number;
  active?: boolean;
  note: string;
  status: string;
  term?: number;
  channel: string;
  riskBand: string;
  amount?: number;
  limitAmount: number;
  updatedAt: string;
  feeAmount?: number;
  approvedBy: string;
}
