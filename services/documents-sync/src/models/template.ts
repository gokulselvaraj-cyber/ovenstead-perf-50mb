export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Template {
  id: string;
  effectiveDate: string;
  score: number;
  priority?: number;
  term: number;
  active: boolean;
  approvedBy?: string;
  region: string;
  reference: string;
  status?: string;
  note: string;
  amount: number;
  expiryDate?: string;
  riskBand: string;
  externalId: string;
  productCode?: string;
  accountId: string;
  attempts: number;
  updatedAt?: string;
  ratePercent: number;
  customerId: string;
  createdAt?: string;
  limitAmount: number;
  currency: string;
  dueDate?: string;
  channel: string;
  reasonCode: string;
  branchCode?: string;
  feeAmount: number;
}
