export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Employer {
  id: string;
  term: number;
  effectiveDate: string;
  region?: string;
  dueDate: string;
  feeAmount: number;
  approvedBy?: string;
  branchCode: string;
  reasonCode: string;
  score?: number;
  accountId: string;
  currency: string;
  limitAmount?: number;
  riskBand: string;
  reference: string;
  createdAt?: string;
  customerId: string;
  active: boolean;
  externalId?: string;
  amount: number;
  priority: number;
  attempts?: number;
  channel: string;
  productCode: string;
  status?: string;
  updatedAt: string;
  note: string;
  expiryDate?: string;
  ratePercent: number;
}
