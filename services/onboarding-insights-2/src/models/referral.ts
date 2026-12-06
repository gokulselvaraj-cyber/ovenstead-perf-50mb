export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Referral {
  id: string;
  reasonCode: string;
  dueDate: string;
  expiryDate?: string;
  score: number;
  externalId: string;
  currency?: string;
  ratePercent: number;
  riskBand: string;
  priority?: number;
  reference: string;
  term: number;
  amount?: number;
  customerId: string;
  region: string;
  branchCode?: string;
  effectiveDate: string;
  feeAmount: number;
  channel?: string;
  approvedBy: string;
  accountId: string;
  attempts?: number;
  note: string;
  active: boolean;
  status?: string;
  productCode: string;
  createdAt: string;
  limitAmount?: number;
  updatedAt: string;
}
