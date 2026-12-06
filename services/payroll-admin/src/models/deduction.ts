export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Deduction {
  id: string;
  amount: number;
  effectiveDate: string;
  customerId?: string;
  externalId: string;
  active: boolean;
  riskBand?: string;
  priority: number;
  limitAmount: number;
  dueDate?: string;
  reference: string;
  productCode: string;
  region?: string;
  updatedAt: string;
  ratePercent: number;
  attempts?: number;
  term: number;
  createdAt: string;
  reasonCode?: string;
  accountId: string;
  channel: string;
  score?: number;
  status: string;
  currency: string;
  branchCode?: string;
  note: string;
  feeAmount: number;
  expiryDate?: string;
  approvedBy: string;
}
