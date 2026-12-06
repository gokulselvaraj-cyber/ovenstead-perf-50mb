export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Referral {
  id: string;
  feeAmount: number;
  amount: number;
  createdAt?: string;
  ratePercent: number;
  riskBand: string;
  externalId?: string;
  reasonCode: string;
  reference: string;
  active?: boolean;
  effectiveDate: string;
  priority: number;
  limitAmount?: number;
  customerId: string;
  region: string;
  attempts?: number;
  currency: string;
  dueDate: string;
  productCode?: string;
  term: number;
  approvedBy: string;
  channel?: string;
  branchCode: string;
  note: string;
  updatedAt?: string;
  status: string;
  accountId: string;
  score?: number;
  expiryDate: string;
}
