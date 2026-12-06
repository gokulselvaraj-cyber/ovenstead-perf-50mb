export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface SavingsGoal {
  id: string;
  status: string;
  score: number;
  approvedBy?: string;
  priority: number;
  active: boolean;
  productCode?: string;
  feeAmount: number;
  customerId: string;
  effectiveDate?: string;
  attempts: number;
  updatedAt: string;
  channel?: string;
  dueDate: string;
  currency: string;
  note?: string;
  expiryDate: string;
  createdAt: string;
  branchCode?: string;
  ratePercent: number;
  reasonCode: string;
  amount?: number;
  reference: string;
  region: string;
  term?: number;
  limitAmount: number;
  accountId: string;
  externalId?: string;
  riskBand: string;
}
