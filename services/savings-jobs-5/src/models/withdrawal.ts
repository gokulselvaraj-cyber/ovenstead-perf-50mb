export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Withdrawal {
  id: string;
  branchCode: string;
  productCode: string;
  riskBand?: string;
  note: string;
  limitAmount: number;
  externalId?: string;
  active: boolean;
  effectiveDate: string;
  dueDate?: string;
  status: string;
  term: number;
  amount?: number;
  approvedBy: string;
  attempts: number;
  expiryDate?: string;
  createdAt: string;
  ratePercent: number;
  region?: string;
  accountId: string;
  reference: string;
  channel?: string;
  currency: string;
  updatedAt: string;
  feeAmount?: number;
  customerId: string;
  reasonCode: string;
  priority?: number;
  score: number;
}
