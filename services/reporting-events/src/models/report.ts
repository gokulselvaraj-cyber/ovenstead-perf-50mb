export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Report {
  id: string;
  active: boolean;
  term: number;
  dueDate?: string;
  reference: string;
  ratePercent: number;
  expiryDate?: string;
  createdAt: string;
  amount: number;
  region?: string;
  priority: number;
  productCode: string;
  score?: number;
  attempts: number;
  feeAmount: number;
  status?: string;
  branchCode: string;
  limitAmount: number;
  customerId?: string;
  note: string;
  reasonCode: string;
  externalId?: string;
  updatedAt: string;
  approvedBy: string;
  accountId?: string;
  riskBand: string;
  channel: string;
  effectiveDate?: string;
  currency: string;
}
