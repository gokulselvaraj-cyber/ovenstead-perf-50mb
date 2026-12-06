export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface IdentityCheck {
  id: string;
  createdAt: string;
  note: string;
  customerId?: string;
  limitAmount: number;
  productCode: string;
  accountId?: string;
  score: number;
  status: string;
  currency?: string;
  attempts: number;
  term: number;
  channel?: string;
  riskBand: string;
  feeAmount: number;
  branchCode?: string;
  region: string;
  amount: number;
  dueDate?: string;
  updatedAt: string;
  reference: string;
  ratePercent?: number;
  reasonCode: string;
  active: boolean;
  effectiveDate?: string;
  approvedBy: string;
  priority: number;
  expiryDate?: string;
  externalId: string;
}
