export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Deduction {
  id: string;
  attempts: number;
  updatedAt: string;
  createdAt?: string;
  reasonCode: string;
  feeAmount: number;
  note?: string;
  ratePercent: number;
  accountId: string;
  limitAmount?: number;
  term: number;
  active: boolean;
  branchCode?: string;
  reference: string;
  externalId: string;
  status?: string;
  channel: string;
  dueDate: string;
  riskBand?: string;
  customerId: string;
  score: number;
  effectiveDate?: string;
  region: string;
  expiryDate: string;
  priority?: number;
  amount: number;
  currency: string;
  approvedBy?: string;
  productCode: string;
}
