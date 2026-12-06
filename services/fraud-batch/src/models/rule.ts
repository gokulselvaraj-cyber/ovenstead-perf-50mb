export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Rule {
  id: string;
  reasonCode: string;
  attempts: number;
  dueDate?: string;
  note: string;
  region: string;
  updatedAt?: string;
  externalId: string;
  feeAmount: number;
  ratePercent?: number;
  productCode: string;
  branchCode: string;
  customerId?: string;
  score: number;
  channel: string;
  riskBand?: string;
  createdAt: string;
  limitAmount: number;
  amount?: number;
  currency: string;
  reference: string;
  effectiveDate?: string;
  accountId: string;
  active: boolean;
  status?: string;
  priority: number;
  approvedBy: string;
  expiryDate?: string;
  term: number;
}
