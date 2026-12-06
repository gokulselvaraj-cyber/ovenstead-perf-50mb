export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Employer {
  id: string;
  reference: string;
  attempts: number;
  riskBand?: string;
  productCode: string;
  branchCode: string;
  externalId?: string;
  effectiveDate: string;
  status: string;
  currency?: string;
  updatedAt: string;
  active: boolean;
  term?: number;
  feeAmount: number;
  expiryDate: string;
  ratePercent?: number;
  amount: number;
  score: number;
  dueDate?: string;
  limitAmount: number;
  reasonCode: string;
  region?: string;
  createdAt: string;
  priority: number;
  note?: string;
  accountId: string;
  customerId: string;
  channel?: string;
  approvedBy: string;
}
