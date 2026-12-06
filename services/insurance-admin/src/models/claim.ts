export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Claim {
  id: string;
  reasonCode: string;
  region: string;
  updatedAt?: string;
  currency: string;
  expiryDate: string;
  note?: string;
  dueDate: string;
  amount: number;
  branchCode?: string;
  productCode: string;
  score: number;
  priority?: number;
  attempts: number;
  accountId: string;
  externalId?: string;
  term: number;
  feeAmount: number;
  limitAmount?: number;
  ratePercent: number;
  active: boolean;
  approvedBy?: string;
  customerId: string;
  effectiveDate: string;
  status?: string;
  reference: string;
  createdAt: string;
  riskBand?: string;
  channel: string;
}
