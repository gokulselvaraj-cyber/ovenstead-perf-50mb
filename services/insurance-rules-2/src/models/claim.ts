export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Claim {
  id: string;
  externalId: string;
  branchCode: string;
  note?: string;
  customerId: string;
  createdAt: string;
  limitAmount?: number;
  region: string;
  reasonCode: string;
  dueDate?: string;
  expiryDate: string;
  updatedAt: string;
  active?: boolean;
  term: number;
  riskBand: string;
  currency?: string;
  status: string;
  attempts: number;
  ratePercent?: number;
  score: number;
  productCode: string;
  feeAmount?: number;
  reference: string;
  approvedBy: string;
  priority?: number;
  amount: number;
  channel: string;
  accountId?: string;
  effectiveDate: string;
}
