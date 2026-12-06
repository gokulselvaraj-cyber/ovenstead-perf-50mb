export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Claim {
  id: string;
  dueDate: string;
  region: string;
  limitAmount?: number;
  externalId: string;
  reference: string;
  currency?: string;
  productCode: string;
  approvedBy: string;
  customerId?: string;
  createdAt: string;
  feeAmount: number;
  reasonCode?: string;
  ratePercent: number;
  attempts: number;
  status?: string;
  note: string;
  channel: string;
  term?: number;
  amount: number;
  branchCode: string;
  accountId?: string;
  updatedAt: string;
  effectiveDate: string;
  priority?: number;
  score: number;
  riskBand: string;
  expiryDate?: string;
  active: boolean;
}
