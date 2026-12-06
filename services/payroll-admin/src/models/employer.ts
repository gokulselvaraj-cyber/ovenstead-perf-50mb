export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Employer {
  id: string;
  active: boolean;
  score: number;
  term?: number;
  priority: number;
  ratePercent: number;
  branchCode?: string;
  region: string;
  riskBand: string;
  reasonCode?: string;
  externalId: string;
  productCode: string;
  feeAmount?: number;
  status: string;
  approvedBy: string;
  effectiveDate?: string;
  currency: string;
  limitAmount: number;
  expiryDate?: string;
  amount: number;
  accountId: string;
  updatedAt?: string;
  dueDate: string;
  reference: string;
  customerId?: string;
  attempts: number;
  createdAt: string;
  channel?: string;
  note: string;
}
