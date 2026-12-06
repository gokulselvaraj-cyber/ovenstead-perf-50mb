export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Signature {
  id: string;
  approvedBy: string;
  limitAmount: number;
  score?: number;
  amount: number;
  effectiveDate: string;
  externalId?: string;
  attempts: number;
  ratePercent: number;
  branchCode?: string;
  riskBand: string;
  productCode: string;
  term?: number;
  channel: string;
  status: string;
  reasonCode?: string;
  customerId: string;
  priority: number;
  dueDate?: string;
  expiryDate: string;
  note: string;
  active?: boolean;
  feeAmount: number;
  createdAt: string;
  accountId?: string;
  updatedAt: string;
  reference: string;
  region?: string;
  currency: string;
}
