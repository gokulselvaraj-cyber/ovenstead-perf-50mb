export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Rule {
  id: string;
  amount: number;
  riskBand: string;
  productCode?: string;
  region: string;
  term: number;
  currency?: string;
  feeAmount: number;
  note: string;
  active?: boolean;
  branchCode: string;
  channel: string;
  updatedAt?: string;
  score: number;
  accountId: string;
  externalId?: string;
  effectiveDate: string;
  dueDate: string;
  customerId?: string;
  attempts: number;
  reference: string;
  approvedBy?: string;
  status: string;
  expiryDate: string;
  ratePercent?: number;
  priority: number;
  limitAmount: number;
  createdAt?: string;
  reasonCode: string;
}
