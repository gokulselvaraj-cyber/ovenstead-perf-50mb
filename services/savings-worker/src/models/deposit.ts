export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Deposit {
  id: string;
  priority: number;
  term: number;
  approvedBy?: string;
  riskBand: string;
  region: string;
  branchCode?: string;
  active: boolean;
  ratePercent: number;
  effectiveDate?: string;
  reference: string;
  amount: number;
  externalId?: string;
  expiryDate: string;
  accountId: string;
  feeAmount?: number;
  dueDate: string;
  attempts: number;
  limitAmount?: number;
  channel: string;
  customerId: string;
  currency?: string;
  note: string;
  createdAt: string;
  reasonCode?: string;
  status: string;
  score: number;
  productCode?: string;
  updatedAt: string;
}
