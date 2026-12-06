export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface SavingsGoal {
  id: string;
  productCode: string;
  channel: string;
  term?: number;
  approvedBy: string;
  attempts: number;
  reference?: string;
  expiryDate: string;
  branchCode: string;
  customerId?: string;
  feeAmount: number;
  riskBand: string;
  ratePercent?: number;
  note: string;
  effectiveDate: string;
  reasonCode?: string;
  limitAmount: number;
  dueDate: string;
  score?: number;
  externalId: string;
  updatedAt: string;
  amount?: number;
  createdAt: string;
  currency: string;
  accountId?: string;
  region: string;
  priority: number;
  active?: boolean;
  status: string;
}
