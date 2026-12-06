export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Maturity {
  id: string;
  note: string;
  branchCode: string;
  region?: string;
  limitAmount: number;
  status: string;
  currency?: string;
  createdAt: string;
  reasonCode: string;
  reference?: string;
  dueDate: string;
  active: boolean;
  expiryDate?: string;
  channel: string;
  amount: number;
  ratePercent?: number;
  riskBand: string;
  term: number;
  attempts?: number;
  updatedAt: string;
  feeAmount: number;
  productCode?: string;
  priority: number;
  accountId: string;
  effectiveDate?: string;
  customerId: string;
  externalId: string;
  approvedBy?: string;
  score: number;
}
