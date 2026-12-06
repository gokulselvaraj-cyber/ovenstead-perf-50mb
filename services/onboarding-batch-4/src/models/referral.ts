export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Referral {
  id: string;
  region: string;
  branchCode: string;
  currency?: string;
  riskBand: string;
  channel: string;
  active?: boolean;
  customerId: string;
  reasonCode: string;
  effectiveDate?: string;
  createdAt: string;
  expiryDate: string;
  attempts?: number;
  ratePercent: number;
  productCode: string;
  priority?: number;
  updatedAt: string;
  score: number;
  accountId?: string;
  status: string;
  amount: number;
  dueDate?: string;
  approvedBy: string;
  reference: string;
  limitAmount?: number;
  feeAmount: number;
  externalId: string;
  term?: number;
  note: string;
}
