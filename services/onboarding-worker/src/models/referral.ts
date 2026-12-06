export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Referral {
  id: string;
  createdAt: string;
  accountId: string;
  updatedAt?: string;
  approvedBy: string;
  channel: string;
  score?: number;
  feeAmount: number;
  amount: number;
  note?: string;
  active: boolean;
  currency: string;
  productCode?: string;
  externalId: string;
  branchCode: string;
  reference?: string;
  region: string;
  expiryDate: string;
  effectiveDate?: string;
  priority: number;
  reasonCode: string;
  attempts?: number;
  customerId: string;
  limitAmount: number;
  status?: string;
  riskBand: string;
  dueDate: string;
  term?: number;
  ratePercent: number;
}
