export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface SavingsGoal {
  id: string;
  limitAmount: number;
  riskBand: string;
  accountId?: string;
  amount: number;
  reasonCode: string;
  currency?: string;
  attempts: number;
  channel: string;
  updatedAt?: string;
  branchCode: string;
  priority: number;
  ratePercent?: number;
  externalId: string;
  approvedBy: string;
  dueDate?: string;
  status: string;
  productCode: string;
  active?: boolean;
  effectiveDate: string;
  note: string;
  feeAmount?: number;
  expiryDate: string;
  reference: string;
  createdAt?: string;
  term: number;
  region: string;
  customerId?: string;
  score: number;
}
