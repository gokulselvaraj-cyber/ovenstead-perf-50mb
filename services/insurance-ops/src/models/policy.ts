export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Policy {
  id: string;
  externalId: string;
  feeAmount: number;
  effectiveDate?: string;
  accountId: string;
  active: boolean;
  note?: string;
  branchCode: string;
  limitAmount: number;
  dueDate?: string;
  riskBand: string;
  channel: string;
  expiryDate?: string;
  customerId: string;
  approvedBy: string;
  updatedAt?: string;
  productCode: string;
  priority: number;
  createdAt?: string;
  score: number;
  term: number;
  currency?: string;
  attempts: number;
  region: string;
  status?: string;
  reference: string;
  amount: number;
  ratePercent?: number;
  reasonCode: string;
}
