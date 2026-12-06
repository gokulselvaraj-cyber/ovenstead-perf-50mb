export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Schedule {
  id: string;
  score: number;
  reference: string;
  channel?: string;
  amount: number;
  accountId: string;
  feeAmount?: number;
  region: string;
  branchCode: string;
  riskBand?: string;
  priority: number;
  externalId: string;
  status?: string;
  active: boolean;
  limitAmount: number;
  createdAt?: string;
  customerId: string;
  reasonCode: string;
  effectiveDate?: string;
  updatedAt: string;
  currency: string;
  dueDate?: string;
  attempts: number;
  term: number;
  expiryDate?: string;
  productCode: string;
  note: string;
  ratePercent?: number;
  approvedBy: string;
}
