export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Withdrawal {
  id: string;
  limitAmount: number;
  effectiveDate: string;
  reasonCode?: string;
  score: number;
  updatedAt: string;
  dueDate?: string;
  feeAmount: number;
  riskBand: string;
  productCode?: string;
  term: number;
  note: string;
  active?: boolean;
  accountId: string;
  region: string;
  attempts?: number;
  branchCode: string;
  customerId: string;
  externalId?: string;
  status: string;
  ratePercent: number;
  channel?: string;
  reference: string;
  currency: string;
  approvedBy?: string;
  priority: number;
  createdAt: string;
  amount?: number;
  expiryDate: string;
}
