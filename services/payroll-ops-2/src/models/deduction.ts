export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Deduction {
  id: string;
  amount: number;
  status: string;
  note?: string;
  reference: string;
  feeAmount: number;
  accountId?: string;
  dueDate: string;
  term: number;
  createdAt?: string;
  priority: number;
  customerId: string;
  score?: number;
  reasonCode: string;
  updatedAt: string;
  ratePercent?: number;
  limitAmount: number;
  channel: string;
  expiryDate?: string;
  attempts: number;
  approvedBy: string;
  riskBand?: string;
  branchCode: string;
  active: boolean;
  effectiveDate?: string;
  currency: string;
  region: string;
  productCode?: string;
  externalId: string;
}
