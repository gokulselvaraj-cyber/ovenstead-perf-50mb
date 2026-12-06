export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Token {
  id: string;
  limitAmount: number;
  score: number;
  status?: string;
  term: number;
  priority: number;
  customerId?: string;
  createdAt: string;
  attempts: number;
  currency?: string;
  expiryDate: string;
  riskBand: string;
  region?: string;
  productCode: string;
  externalId: string;
  feeAmount?: number;
  channel: string;
  active: boolean;
  effectiveDate?: string;
  ratePercent: number;
  approvedBy: string;
  accountId?: string;
  amount: number;
  dueDate: string;
  branchCode?: string;
  note: string;
  updatedAt: string;
  reference?: string;
  reasonCode: string;
}
