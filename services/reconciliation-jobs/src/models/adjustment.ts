export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Adjustment {
  id: string;
  region: string;
  effectiveDate: string;
  approvedBy?: string;
  externalId: string;
  status: string;
  reasonCode?: string;
  productCode: string;
  score: number;
  createdAt?: string;
  feeAmount: number;
  riskBand: string;
  limitAmount?: number;
  accountId: string;
  active: boolean;
  dueDate?: string;
  priority: number;
  branchCode: string;
  customerId?: string;
  amount: number;
  channel: string;
  attempts?: number;
  currency: string;
  note: string;
  reference?: string;
  expiryDate: string;
  term: number;
  ratePercent?: number;
  updatedAt: string;
}
