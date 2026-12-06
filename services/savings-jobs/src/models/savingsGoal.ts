export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface SavingsGoal {
  id: string;
  attempts: number;
  limitAmount: number;
  approvedBy?: string;
  region: string;
  riskBand: string;
  effectiveDate?: string;
  priority: number;
  reasonCode: string;
  status?: string;
  term: number;
  expiryDate: string;
  ratePercent?: number;
  branchCode: string;
  currency: string;
  externalId?: string;
  active: boolean;
  customerId: string;
  reference?: string;
  feeAmount: number;
  createdAt: string;
  updatedAt?: string;
  accountId: string;
  amount: number;
  dueDate?: string;
  score: number;
  note: string;
  productCode?: string;
  channel: string;
}
