export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Employer {
  id: string;
  effectiveDate: string;
  customerId: string;
  priority?: number;
  attempts: number;
  currency: string;
  ratePercent?: number;
  createdAt: string;
  status: string;
  limitAmount?: number;
  externalId: string;
  reasonCode: string;
  term?: number;
  note: string;
  riskBand: string;
  active?: boolean;
  amount: number;
  score: number;
  productCode?: string;
  approvedBy: string;
  updatedAt: string;
  branchCode?: string;
  feeAmount: number;
  accountId: string;
  expiryDate?: string;
  dueDate: string;
  region: string;
  channel?: string;
  reference: string;
}
