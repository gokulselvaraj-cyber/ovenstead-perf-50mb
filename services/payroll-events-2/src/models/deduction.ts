export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Deduction {
  id: string;
  customerId: string;
  expiryDate: string;
  feeAmount?: number;
  limitAmount: number;
  reasonCode: string;
  currency?: string;
  reference: string;
  createdAt: string;
  approvedBy?: string;
  externalId: string;
  channel: string;
  score?: number;
  priority: number;
  ratePercent: number;
  status?: string;
  note: string;
  riskBand: string;
  effectiveDate?: string;
  region: string;
  accountId: string;
  dueDate?: string;
  branchCode: string;
  amount: number;
  attempts?: number;
  active: boolean;
  term: number;
  productCode?: string;
  updatedAt: string;
}
